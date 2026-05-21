/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1054Dao;
import com.pridesyserp.hr.jpa.entity.HrJobReqApproval;
import com.pridesyserp.hr.jpa.entity.HrReq;
import com.pridesyserp.hr.jpa.entity.HrReqdtl;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.HrJobApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrReqRepo;
import com.pridesyserp.hr.jpa.repo.HrReqdtlRepo;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1054 Requisition
 */
@Service
public class HR1054Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrReqRepo masterRepo;
    @Autowired
    HrReqdtlRepo dtlRepo;

    @Autowired
    HrJobApprovalRepo hrJobApprovalRepo;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1054Dao dao;

    @Transactional
    public List<HrReq> saveReq(List<HrReq> masterList) {

        return modelService.saveDtlsWithId(masterRepo, masterList);
    }

    @Transactional
    public HrReq saveReq(HrReq master) {
        modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master.REQ_ID = "MR" + master.REQ_ID;

        }
        master.STATUS = "W";
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public HrReq saveMap(HashMap<String,Object> master) {
        HrReqdtl hrReqdtl = new HrReqdtl();
        ObjectMapper mapObject = new ObjectMapper();
        HrReq hrReq = ParserUtils.mapToModel(new HrReq(), master);
        modelService.bindAccessInfoWithNoAndIdWhenInsert(hrReq);
        if (hrReq.SQL_STATE == Model.SQL_STATE_INSERT) {
            hrReq.REQ_ID = "MR" + hrReq.REQ_ID;
        }
        hrReq.STATUS = "W";
        hrReq = modelService.saveMap(masterRepo, hrReq,master, true);
        
        if (master.get("DTL_LIST") != null) {
            List<HashMap<String,Object>> listData = mapObject.convertValue(master.get("DTL_LIST"),List.class);
            hrReq.DTL_LIST = modelService.saveDtlsMap(dtlRepo, hrReq, listData,hrReqdtl);
        }
        return hrReq;
    }

    @Transactional
    public boolean delete(Long reqNo) {
        dtlRepo.delete(reqNo);
        masterRepo.deleteById(reqNo);
        return true;
        //REQ_NO
    }

    @Transactional
    public Map proceDelete(Long reqNo) {

        Map result = dao.proceDelete(reqNo);

        return result;

    }

//    @Transactional
//    public List<HrJobReqApproval> saveApprovalPath(List<HrJobReqApproval> data) {
//        List<HrJobReqApproval> resultApprovalList = new ArrayList();
//
//        List approvalNoList = hrJobApprovalRepo.findAllByReqNo(data.get(0).REQ_NO);
//
//        if (!approvalNoList.isEmpty()) {
//            approvalNoList.forEach(approvalNo -> {
//                hrJobApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
//            });
//        }
//
//        for (HrJobReqApproval approval : data) {
//
//            modelService.bindAccessInfoWithNoWhenInsert(approval);
//            approval = modelService.save(hrJobApprovalRepo, approval);
//            resultApprovalList.add(approval);
//        }
//
//        return resultApprovalList;
//    }
    @Transactional
    public List<SaAppsetApproval> saveApprovalPath(List<SaAppsetApproval> data) {

        List<SaAppsetApproval> resultApprovalList = new ArrayList();

        List approvalNoList = saAppsetApprovalRepo.findAllByRefPkNo(data.get(0).REF_PK_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                saAppsetApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (SaAppsetApproval approval : data) {
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(saAppsetApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }
    
    

    //#API_SECTION#
}
