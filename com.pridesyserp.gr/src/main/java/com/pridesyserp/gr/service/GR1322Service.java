package com.pridesyserp.gr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1322Dao;
import java.util.Calendar;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus; 

@Service
public class GR1322Service {

    private static Logger logger = LoggerFactory.getLogger(GR1322Service.class);

    @Autowired
    ModelService modelService;

    @Autowired
    private CommonService commonService;

    @Autowired
    private GR1322Dao gr1322Dao;

    public AppResponse getSampleRegisterForMerchandiser(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {
            List<Map<String, Object>> row = gr1322Dao.getSampleRegisterForMerchandiser(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
                result.put(KEY.META_DATA, commonService.getMenuPath("GR_1322"));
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
