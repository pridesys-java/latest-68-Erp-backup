/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1029Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1029Service {

    @Autowired
    AuthService auth;
    @Autowired
    InTrnRepo masterRepo;
    @Autowired
    InTrndtlRepo dtlRepo;
    @Autowired
    InLocationRepo dtlLocationRepo;

    @Autowired
    InItemsrlRepo dtlItemsrlRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    IN1029Dao dao;
    @Autowired
    KeyDao keyDao;
    @Autowired
    private CommonService commonService;

    @Transactional
    public Map<String, Object> save(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
        if (request.get("DTL_LIST") != null) {
            masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InTrndtl.class));
        }

        ObjectMapper objectMapper = new ObjectMapper();
        InTrn master = objectMapper.convertValue(masterData, InTrn.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            master.RCV_FLAG = 1L;
            Map result = dao.in1029TurnPreInsert(master, request);

            master.TRN_ID = ParserUtils.getString(result, "P_OUT_TRN_ID");
            master.RCV_FLAG = ParserUtils.getLong(result, "P_RCV_FLAG");
            master.CURRENCY_NO = ParserUtils.getLong(result, "P_OUT_CURRENCY_NO");
            master.EXCHANGE_RATE = ParserUtils.getDouble(result, "P_OUT_EXCHANGE_RATE");

            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(InTrn.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
            request.put("TRN_ID", master.TRN_ID);
            request.put("RCV_FLAG", master.RCV_FLAG);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

            Map result = dao.in1029TurnPreUpdate(master, request);

            masterData.put("CURRENCY_NO", ParserUtils.getLong(result, "P_OUT_CURRENCY_NO"));
            request.put("CURRENCY_NO", ParserUtils.getLong(result, "P_OUT_CURRENCY_NO"));

            masterData.put("EXCHANGE_RATE", ParserUtils.getDouble(result, "P_OUT_EXCHANGE_RATE"));
            request.put("EXCHANGE_RATE", ParserUtils.getDouble(result.get("P_OUT_EXCHANGE_RATE").toString()));

            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
        }
        if (master.DTL_LIST != null) {
            List<Map<String, Object>> dtlList = (List<Map<String, Object>>) request.get("DTL_LIST");
            List<Map<String, Object>> responseList = new ArrayList<>();

            for (Map<String, Object> data : dtlList) {
                Map<String, Object> dtlData = modelService.filterByEntity(data, InTrndtl.class);

                InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

                if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
                    dtlTrn = modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);

                    dtlTrn.TRN_NO = master.TRN_NO;
                    dtlTrn.TRN_DATE = master.TRN_DATE;
                    dtlTrn.CURR_BU = master.CURR_BU;
                    dtlTrn.FLAG = 1L;
                    Map result = dao.procDataDelete(dtlTrn);
                    dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

                    Map preInsertResult = dao.in1029TurndtlPreInsert(master, dtlTrn, request);

                    dtlTrn.UNIT_PRICE = ParserUtils.getDouble(preInsertResult, "P_OUT_UNIT_PRICE");
                    data.put("UNIT_PRICE", dtlTrn.UNIT_PRICE);

                    dtlTrn.ACT_UNIT_PRICE = ParserUtils.getDouble(preInsertResult, "P_OUT_ACT_UNIT_PRICE");
                    data.put("ACT_UNIT_PRICE", dtlTrn.ACT_UNIT_PRICE);


                    dtlTrn = modelService.save(dtlRepo, dtlTrn);

                    data.put("TRN_NO", dtlTrn.TRN_NO);
                    data.put("TRN_DATE", dtlTrn.TRN_DATE);
                    data.put("CURR_BU", dtlTrn.CURR_BU);
                    data.put("FLAG", 1L);
                    data.put("P_NO", dtlTrn.P_NO);
                    data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
                    data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

                } else if ((dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE)) {
                    dtlTrn.TRN_NO = master.TRN_NO;
                    dtlTrn.TRN_DATE = master.TRN_DATE;
                    dtlTrn.CURR_BU = master.CURR_BU;
                    dtlTrn.FLAG = 1L;
                    Map result = dao.procDataDelete(dtlTrn);
                    dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

                    Map updateResult = dao.in1029TurndtlPreUpdate(master, dtlTrn, request);

                    dtlData.put("UNIT_PRICE", ParserUtils.getDouble(updateResult, "P_OUT_UNIT_PRICE"));
                    dtlData.put("ACT_UNIT_PRICE", ParserUtils.getDouble(updateResult, "P_OUT_ACT_UNIT_PRICE"));

                    commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), InTrndtl.class, dtlData);

                    data.put("UNIT_PRICE", ParserUtils.getDouble(updateResult, "P_OUT_UNIT_PRICE"));
                    data.put("ACT_UNIT_PRICE", ParserUtils.getDouble(updateResult, "P_OUT_ACT_UNIT_PRICE"));
                }

                if (request.get("DTL_LIST_ITEM_SRL") != null) {
                    if (data.get("SRL_FLAG") != null) {
                        dtlTrn.SRL_FLAG = Long.parseLong(data.get("SRL_FLAG").toString());
                    }

                    List<Map<String, Object>> srlDtlList = saveSrlDtls(master, dtlTrn,
                            (List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

                    request.put("DTL_LIST_ITEM_SRL", srlDtlList);
                }

                if (request.get("DTL_LIST_LOCATION") != null) {
                    List<Map<String, Object>> locationDtlList = saveLocationDtls(master, dtlTrn,
                            (List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

                    request.put("DTL_LIST_LOCATION", locationDtlList);
                }

                if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
                    dtlTrn.TRN_NO = master.TRN_NO;
                    dtlTrn.TRN_DATE = master.TRN_DATE;
                    dtlTrn.CURR_BU = master.CURR_BU;
                    dtlTrn.FLAG = 1L;
                    Map result = dao.procDataDelete(dtlTrn);
                    dtlTrn.P_NO = ParserUtils.getLong(result, "P_TRNDTL_NO");

                    if (dtlTrn.P_NO >= 0) {
                        dtlLocationRepo.delete(dtlTrn.TRND_NO);
                        dtlItemsrlRepo.delete(dtlTrn.TRND_NO);
                        dtlRepo.deleteById(dtlTrn.TRND_NO);
                    }
                }

                responseList.add(data);
            }

            request.put("DTL_LIST", responseList);
        }

        return request;

    }

    @Transactional
    private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master, InTrndtl dtlTrn,
                                                                                     List<Map<String, Object>> dtlList, Class<N> entityClass) {

        List<Map<String, Object>> responseList = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        for (Map<String, Object> data : dtlList) {
            Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
            InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

            if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
                dtlSrl.TRND_NO = dtlTrn.TRND_NO;
                modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
                dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);

                data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
                data.put("TRND_NO", dtlTrn.TRND_NO);
                data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

                responseList.add(data);

            } else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {

                if (dtlTrn.SRL_FLAG == 3) {
                    if (dtlSrl.SERIAL_NO == null) {
                        dtlSrl.MSG_ITM_SRL = "'Serial No cannot be blank!";
                        return null;
                    }
                    dao.procFabSrl3DataDelete(dtlSrl);

                } else if (dtlTrn.SRL_FLAG == 2) {
                    dao.procfabSrl2DataDelete(dtlSrl);
                    if (dtlSrl.BATCH_QTY == null) {
                        dtlSrl.BATCH_QTY = 0.00;
                    }
                    if (dtlSrl.BATCH_QTY < 0.00) {
                        dtlSrl.MSG_ITM_SRL = "Serial Qty cannot be blank/zero";
                        return null;
                    }
                }

                dtlData.put("TRN_NO", master.TRN_NO);
                dtlData.put("CURR_BU", master.CURR_BU);
                dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);
                dtlData.put("BATCH_QTY", dtlSrl.BATCH_QTY);

                dao.in1029InCommItemSrlPreUpdate(master, data, dtlSrl, dtlTrn);

                commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);

                data.put("TRN_NO", master.TRN_NO);
                data.put("CURR_BU", master.CURR_BU);
                data.put("ITEM_NO", dtlTrn.ITEM_NO);
                data.put("BATCH_QTY", dtlSrl.BATCH_QTY);

                responseList.add(data);
            } else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {

                if (dtlTrn.SRL_FLAG == 5) {
                    dtlSrl.CURR_BU = master.CURR_BU;
                    dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
                    dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
                    dao.procFabSrl3DataDelete(dtlSrl);
                    if (dtlSrl.P_NO >= 0) {
                        dao.in1029InCommItemSrlPreDelete(master, data, dtlSrl, dtlTrn);
                        dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
                    }
                } else if (dtlTrn.SRL_FLAG == 3) {
                    dtlSrl.CURR_BU = master.CURR_BU;
                    dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
                    dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
                    dao.procFabSrl3DataDelete(dtlSrl);
                    if (dtlSrl.P_NO >= 0) {
                        dao.in1029InCommItemSrlPreDelete(master, data, dtlSrl, dtlTrn);
                        dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
                    }
                } else if (dtlTrn.SRL_FLAG == 2) {
                    dtlSrl.CURR_BU = master.CURR_BU;
                    dtlSrl.ITEM_NO = dtlTrn.ITEM_NO;
                    dtlSrl.SO_DTL_NO = dtlTrn.SO_DTL_NO;
                    // dao.procfabSrl2DataDelete_11(dtlSrl);
                    if (dtlTrn.P_NO >= 0) {
                        dao.in1029InCommItemSrlPreDelete(master, data, dtlSrl, dtlTrn);
                        dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
                    }
                }
            }
        }

        return responseList;

    }

    @Transactional
    private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrn master, InTrndtl dtlTrn,
                                                                                          List<Map<String, Object>> dtlList, Class<N> entityClass) {

        List<Map<String, Object>> responseList = new ArrayList<>();
        ObjectMapper objectMapper = new ObjectMapper();

        for (Map<String, Object> data : dtlList) {
            Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
            InLocation dtlLoc = objectMapper.convertValue(dtlData, InLocation.class);

            if (dtlLoc.SQL_STATE == Model.SQL_STATE_INSERT) {
                dtlLoc.TRND_NO = dtlTrn.TRND_NO;
                modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);
                dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

                data.put(commonService.getPkName(entityClass), dtlLoc.pickNo());
                data.put("TRND_NO", dtlLoc.TRND_NO);
                data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

                responseList.add(data);

            } else if (dtlLoc.SQL_STATE == Model.SQL_STATE_UPDATE) {

                dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
                dtlLoc.CURR_BU = master.CURR_BU;
                dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
                dtlLoc.TRN_DATE = master.TRN_DATE;
                dtlLoc.LOC_NO = dtlLoc.LOCATION_NO;
                dtlLoc.QTY = dtlLoc.LOC_QTY;
                dtlLoc.FLAG = 1L;
                dao.processLocSrlDat0Delete(dtlLoc);
                if (dtlLoc.P_NO >= 0) {

                    dao.in1029LocationPreUpdate(master, dtlTrn, dtlLoc);
                    dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

                }

                dtlData.put("ITEM_NO", dtlTrn.ITEM_NO);
                dtlData.put("CURR_BU", master.CURR_BU);
                dtlData.put("SOURCE_NO", dtlTrn.ITEM_NO);
                dtlData.put("TRN_DATE", master.TRN_DATE);
                dtlData.put("LOC_NO", dtlLoc.LOC_NO);
                dtlData.put("QTY", dtlLoc.LOC_QTY);
                dtlData.put("FLAG", dtlLoc.FLAG);

                commonService.updateBySqlQueryForDynamicJson(dtlLoc.pickTableName(), entityClass, dtlData);

                data.put("ITEM_NO", dtlTrn.ITEM_NO);
                data.put("CURR_BU", master.CURR_BU);
                data.put("SOURCE_NO", dtlTrn.ITEM_NO);
                data.put("TRN_DATE", master.TRN_DATE);
                data.put("LOC_NO", dtlLoc.LOC_NO);
                data.put("QTY", dtlLoc.LOC_QTY);
                data.put("FLAG", dtlLoc.FLAG);

                responseList.add(data);
            } else if (dtlLoc.SQL_STATE == Model.SQL_STATE_DELETE) {
                dtlLoc.ITEM_NO = dtlTrn.ITEM_NO;
                dtlLoc.CURR_BU = master.CURR_BU;
                dtlLoc.SOURCE_NO = dtlTrn.ITEM_NO;
                dtlLoc.TRN_DATE = master.TRN_DATE;
                dtlLoc.TRN_NO = master.TRN_NO;
                dtlLoc.LOC_NO = dtlLoc.LOCATION_NO;
                dtlLoc.QTY = dtlLoc.LOC_QTY;

                dtlLoc.FLAG = 0L;

                dao.processLocSrlDat0Delete(dtlLoc);
                if (dtlLoc.P_NO >= 0) {
                    dao.in1029LocationPreDelete(master, dtlTrn, dtlLoc);
                    dtlLocationRepo.deleteById(dtlLoc.pickNo());

                }
            }
        }

        return responseList;
    }

    @Transactional
    public List<Map<String, Object>> saveLocation(List<Map<String, Object>> request) {
        List<Map<String, Object>> response = modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
        return response;
    }

    @Transactional
    public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> requestList) {

        List<Map<String, Object>> responseList = new ArrayList<>();

        for (Map<String, Object> masterMap : requestList) {
            Map<String, Object> masterData = modelService.filterByEntity(masterMap, InItemsrl.class);
            ObjectMapper objectMapper = new ObjectMapper();
            InItemsrl master = objectMapper.convertValue(masterData, InItemsrl.class);

            if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(dtlItemsrlRepo, master);

                masterMap.put(commonService.getPkName(InItemsrl.class), master.pickNo());
                masterMap.put("SQL_STATE", Model.SQL_STATE_UPDATE);

            } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
                commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InItemsrl.class, masterMap);
            }

            if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
                if (master.SRL_RANGE_FLAG == 1L) {
                    dtlItemsrlRepo.updateItemSrlRangeStock(master.ISU_QTY, master.ITEMSRL_NO);
                }
                dtlItemsrlRepo.deleteById(master.pickNo());

            }

            responseList.add(masterData);
        }

        return responseList;

    }

    @Transactional
    public void deleteItemSrl(InItemsrl master) {
        if (master.SRL_RANGE_FLAG == 1L) {
            dtlItemsrlRepo.updateItemSrlRangeStock(master.ISU_QTY, master.ITEMSRL_NO);
        }
        dtlItemsrlRepo.deleteById(master.pickNo());

    }

    @Transactional
    public boolean deleteByTrnNo(Long trnNo) {
        dtlLocationRepo.deleteByTrnNo(trnNo);
        dtlItemsrlRepo.deleteByTrnNo(trnNo);
        dtlRepo.deleteByTrnNo(trnNo);
        masterRepo.deleteById(trnNo);

        return true;
        // TRN_NO
    }

    @Transactional
    public boolean deleteByTrndNo(Long trndNo) {
        dtlLocationRepo.delete(trndNo);
        dtlItemsrlRepo.delete(trndNo);
        dtlRepo.deleteById(trndNo);

        return true;
        // TRND_NO
    }

    @Transactional
    public Map processItemSrlStock(InTrndtl master) {
        Map result = dao.procItemSrlRangeStock(master);
        return result;

    }

    @Transactional
    public boolean deleteItemSrl(Long trndNo, Long itemNo) {
        dtlItemsrlRepo.deleteByTrndNoItemNo(trndNo, itemNo);
        return true;
    }

    public List<Map<String, Object>> procGetStockQty(List<Map<String, Object>> masterList) {

        List<Map<String, Object>> respose = new ArrayList<>();

        for (Map<String, Object> data : masterList) {

            data = dao.procGetStockQty(data);
            respose.add(data);
        }
        return respose;

    }

    @Transactional
    public Map procDeleteeChk3(InItemsrl master) {
        Map result = dao.procFabSrl3DataDeleteChk(master);
        return result;

    }

    @Transactional
    public Map procDeleteeChk2(InItemsrl master) {
        Map result = dao.procfabSrl2DataDelete2(master);
        return result;

    }

}
