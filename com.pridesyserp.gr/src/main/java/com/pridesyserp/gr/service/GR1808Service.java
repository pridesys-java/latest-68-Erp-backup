/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1806Dao;
import com.pridesyserp.gr.dao.GR1808Dao;
import com.pridesyserp.gr.jpa.entity.GrImport;
import com.pridesyserp.gr.jpa.entity.GrImportaddicol;
import com.pridesyserp.gr.jpa.entity.GrImportaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrPiDiscount;
import com.pridesyserp.gr.jpa.repo.GrImportRepo;
import com.pridesyserp.gr.jpa.repo.GrImportactivitiyRepo;
import com.pridesyserp.gr.jpa.repo.GrImportaddicolRepo;
import com.pridesyserp.gr.jpa.repo.GrImportaddicolheadRepo;
import com.pridesyserp.gr.jpa.repo.GrImportdocRepo;
import com.pridesyserp.gr.jpa.repo.GrImportpiRepo;
import com.pridesyserp.gr.jpa.repo.GrPiDiscountRepo;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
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
public class GR1808Service {

    private static Logger logger = LoggerFactory.getLogger(GR1808Service.class);

    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;

    @Autowired
    private CommonService commonService;
    
    @Autowired
    GR1808Dao gr1808Dao;

    @Autowired
    GR1806Dao dao;

    public AppResponse getShipmentClearing(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = gr1808Dao.getShipmentClearing(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
                result.put(KEY.META_DATA, commonService.getMenuPath("GR_1710"));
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

    public AppResponse updateShipmentClearing(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            int status = gr1808Dao.updateShipmentClearing(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, commonService.getMenuPath("GR_1710"));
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

    public AppResponse shipmentDetails(Long importNo) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {
            Map<String,Object> params = new HashMap<>();
            params.put("IMPORT_NO", importNo);
            
            List<Map<String, Object>> rows = gr1808Dao.shipmentDetails(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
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

    public AppResponse removeLogistic(Long transportId) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        Map<String,Object> params = new HashMap<>();
        params.put("IMPORTPORTDEL_NO", transportId);
        try {

            int status = gr1808Dao.removeLogistic(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, status);
                result.put(KEY.META_DATA, commonService.getMenuPath("GR_1710"));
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

    public AppResponse getCommentDetails(String refId) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {
            Map<String,Object> params = new HashMap<>();
            params.put("refId", refId);
            
            List<Map<String, Object>> rows = gr1808Dao.shipmentDetails(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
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

}
