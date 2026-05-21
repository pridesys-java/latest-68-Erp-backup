/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1011Dao;
import com.pridesyserp.sl.jpa.entity.SlAdjInvoice;
import com.pridesyserp.sl.jpa.entity.SlPi;
import com.pridesyserp.sl.jpa.entity.SlPidtl;
import com.pridesyserp.sl.jpa.entity.SlPidtlIteminfo;
import com.pridesyserp.sl.jpa.entity.SlPiterm;
import com.pridesyserp.sl.jpa.entity.SlTermsetup;
import com.pridesyserp.sl.jpa.repo.SlAdjInvoiceRepo;
import com.pridesyserp.sl.jpa.repo.SlPiRepo;
import com.pridesyserp.sl.jpa.repo.SlPidtlIteminfoRepo;
import com.pridesyserp.sl.jpa.repo.SlPidtlRepo;
import com.pridesyserp.sl.jpa.repo.SlPitermRepo;
import com.pridesyserp.sl.jpa.repo.SlTermsetupRepo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.sql.DataSource;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1011Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SlPiRepo masterRepo;
    @Autowired
    SlPidtlRepo dtlRepo;

    @Autowired
    SlPitermRepo piTermRepo;

    @Autowired
    SlPidtlIteminfoRepo pidtlIteminfoRepo;

    @Autowired
    SlTermsetupRepo termsStupRepo;

    @Autowired
    SlAdjInvoiceRepo adjInvoiceRepo;

    @Autowired
    SL1011Dao dao;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    private CommonService commonService;

    @Transactional
    public Map<String, Object> saveProformaInvoice(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SlPi.class);
        ObjectMapper objectMapper = new ObjectMapper();
        SlPi master = objectMapper.convertValue(masterData, SlPi.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            Map result = dao.sl1011PiPreInsert(request);

            if (result.get("P_OUT_STATUS_NO") != null) {
                master.STATUS_NO = Long.parseLong(result.get("P_OUT_STATUS_NO").toString());
            }
            if (result.get("P_OUT_PI_ID") != null) {
                master.PI_ID = result.get("P_OUT_PI_ID").toString();
            }

            modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);
            masterRepo.flush();
            
            request.put(commonService.getPkName(SlPi.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
            request.put("PI_ID", master.PI_ID);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            Map result = dao.sl1011PiPreUpdate(request);
            if (result.get("P_OUT_PI_ID") != null) {
                masterData.put("PI_ID", result.get("P_OUT_PI_ID").toString());
            }
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPi.class, masterData);
            request.put("PI_ID", result.get("P_OUT_PI_ID").toString());
        }

        dao.slpiPostInsert(master);

        if (request.get("DTL_LIST") != null) {
            List<Map<String, Object>> dtlList = saveSlPiDtls(request, master,
                    (List<Map<String, Object>>) request.get("DTL_LIST"), SlPidtl.class);

            request.put("DTL_LIST", dtlList);

        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            Map result = dao.sl1011PiPreDelete(request);
            masterRepo.deleteById(master.pickNo());
            masterRepo.flush();
        }

        return request;
    }

    private <M extends Model, N extends Model> List<Map<String, Object>> saveSlPiDtls(Map<String, Object> request,
                                                                                      SlPi master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

        List<Map<String, Object>> responseList = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        for (Map<String, Object> data : dtlList) {
            Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
            SlPidtl dtl = objectMapper.convertValue(dtlData, SlPidtl.class);

            if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                Map result = dao.sl1011PiDtlPreInsert(data);

                if (result.get("P_OUT_QTY") != null) {
                    dtl.QTY = Double.parseDouble(result.get("P_OUT_QTY").toString());
                }

                dtl.PI_NO = master.pickNo();
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                dtl = modelService.save(dtlRepo, dtl);
                dtlRepo.flush();

                data.put(commonService.getPkName(entityClass), dtl.pickNo());
                data.put("PI_NO", dtl.PI_NO);
                data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

                responseList.add(data);

            } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                dao.sl1011PiDtlPreUpdate(data);
                commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);

                responseList.add(data);
            } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                dao.sl1011PiDtlPreDelete(data);
                dtlRepo.deleteById(dtl.pickNo());
                dtlRepo.flush();
            }
        }

        return responseList;
    }


    @Transactional
    public List<Map<String, Object>> saveTermSetup(List<Map<String, Object>> request) {
        List<Map<String, Object>> response = modelService.saveDtl(termsStupRepo, request, SlTermsetup.class);
        return response;
    }

    @Transactional
    public Map<String, Object> saveProformaInvoiceDtl(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SlPidtl.class);
        if (request.get("DTL_LIST") != null) {
            masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlAdjInvoice.class));
        }

        ObjectMapper objectMapper = new ObjectMapper();
        SlPidtl master = objectMapper.convertValue(masterData, SlPidtl.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(SlPidtl.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPidtl.class, masterData);
        }

        if (master.DTL_LIST != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(adjInvoiceRepo, master,
                    (List<Map<String, Object>>) request.get("DTL_LIST"), SlAdjInvoice.class);

            request.put("DTL_LIST", dtlList);
        }

        return request;
    }

    @Transactional
    public boolean delete(Long piNo) {
        adjInvoiceRepo.delete(piNo);
        dtlRepo.delete(piNo);
        piTermRepo.delete(piNo);
        pidtlIteminfoRepo.delete(piNo);
        masterRepo.deleteById(piNo);
        return true;
        // PI_NO
    }

    @Autowired
    private DataSource dataSource;

    @Transactional
    public boolean deleteDtl(Long piDtlNo) {
        adjInvoiceRepo.deleteDtl(piDtlNo);

        dtlRepo.deleteById(piDtlNo);
        return true;
    }

    @Transactional
    public List<Map> saveApproveFlag(List<SlPi> master) {
        List<Map> result = dao.saveApproveFlag(master);
        return result;
    }

    @Transactional
    public List<Map> saveCreateAmendent(List<SlPi> master) {
        List<Map> result = dao.saveCreateAmendent(master);
        return result;

    }

    @Transactional
    public Map<String, Object> convertToActualPi(List<Map<String, Object>> request) {
        Map<String, Object> response = dao.convertToActualPi(request);
        return response;
    }

    @Transactional
    public List<Map<String, Object>> saveSlpiTerm(List<Map<String, Object>> request) {
        List<Map<String, Object>> response = modelService.saveDtl(piTermRepo, request, SlPiterm.class);
        return response;
    }

    public Map<String, Object> saveSlPidtlIteminfo(Map<String, Object> request) {
        Map<String, Object> masterData = modelService.filterByEntity(request, SlPidtlIteminfo.class);
        ObjectMapper objectMapper = new ObjectMapper();
        SlPidtlIteminfo master = objectMapper.convertValue(masterData, SlPidtlIteminfo.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(pidtlIteminfoRepo, master);

            request.put(commonService.getPkName(SlPidtlIteminfo.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlPidtlIteminfo.class, masterData);
        } else if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            pidtlIteminfoRepo.deleteById(master.pickNo());
        }

        return request;
    }

}
