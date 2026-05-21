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
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1028Dao;
import com.pridesyserp.gr.dao.GRCommonDao;
import com.pridesyserp.gr.dto.BillPaymentDtlDto;
import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.dto.BillPaymentdistDto;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author Shahad Al Alam
 */
@Service
public class GRCommonService {

    private static Logger logger = LoggerFactory.getLogger(GR2702Service.class);

    @Autowired
    ModelService modelService;

    @Autowired
    private CommonService commonService;

    @Autowired
    AuthService auth;

    @Autowired
    GRCommonDao gRCommonDao;
    
    @Autowired
    SpRepo spRepo;
    
    public AppResponse getOurRefByBuyer(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = gRCommonDao.getOurRefByBuyer(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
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
