/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1709Dao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class GR1709Service {

    private static Logger logger = LoggerFactory.getLogger(GR2702Service.class);

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    KeyDao keyDao;

    @Autowired
    GR1709Dao dao;
    
    @Autowired
    SpRepo spRepo;

    @Transactional
    public AppResponse one_colorMultiplePart(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.one_colorMultiplePart(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse setPlanHaltGrantDtlMethod(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.setPlanHaltGrantDtlMethod(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse setPlanHaltRevokeDtlMethod(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.setPlanHaltRevokeDtlMethod(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse learningCurveSmvInsert(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.learningCurveSmvInsert(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse learningCurveSmvUpdate(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.learningCurveSmvUpdate(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Transactional
    public AppResponse learningCurveSmvDelete(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = dao.learningCurveSmvDelete(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, "NULL_VALUE");
            } catch (Exception ex) {
                logger.info("JSON_EXCEPTION " + ex.getMessage());
            }

            return AppResponse.build(HttpStatus.OK).body(result);
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }
//
//    // @Transactional
//    public List<BillPaymentDtlDto> SaveBillPaymentDtl(List<BillPaymentDtlDto> slInvoicedtl, Long billPayNo) {
//        List<BillPaymentDtlDto> resultDtl = new ArrayList<>();
//        for (BillPaymentDtlDto dtlList : slInvoicedtl) {
//            dtlList.BILL_PAYNO = billPayNo;
//            dtlList.SS_CREATOR = auth.getUserNo();
//            dtlList.SS_OG_NO = auth.getCompanyNo();
//            dtlList.SS_MODIFIER = auth.getUserNo();
//            dtlList.COMPANY_NO = auth.getCompanyNo();
//            dtlList.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
//            dtlList.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
//            BillPaymentDtlDto invldtl = dao.saveBillPaymentDtl(dtlList);
//            if (invldtl.SQL_STATE != KEY.SQL_DELETE) {
//
//                resultDtl.add(invldtl);
//            }
//
//        }
//        return resultDtl;
//    }
//
//    //  @Transactional
//    public List<BillPaymentdistDto> SaveBillPaymentdist(List<BillPaymentdistDto> slCollectio, Long billPayNo) {
//        List<BillPaymentdistDto> resultDtl = new ArrayList<>();
//        for (BillPaymentdistDto dtlList : slCollectio) {
//            dtlList.BILL_PAYNO = billPayNo;
//            dtlList.SS_CREATOR = auth.getUserNo();
//            dtlList.SS_OG_NO = auth.getCompanyNo();
//            dtlList.SS_MODIFIER = auth.getUserNo();
//            dtlList.COMPANY_NO = auth.getCompanyNo();
//            dtlList.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
//            dtlList.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault()).format(new java.util.Date());
//            BillPaymentdistDto invldtl = dao.saveBillPaymentdist(dtlList);
//            if (invldtl.SQL_STATE != KEY.SQL_DELETE) {
//
//                resultDtl.add(invldtl);
//            }
//
//        }
//        return resultDtl;
//    }
//
//    @Transactional
//    public Map savePostVoucher(BillPaymentDto master) {        
//        Map result = dao.savePostVoucher(master);
//        return result;
//
//    }
//
//    @Transactional
//    public boolean delete(Long billPayNo) {
//        dao.removeBill(billPayNo);
//        return true;
//        //BILL_PAYNO
//    }
}
