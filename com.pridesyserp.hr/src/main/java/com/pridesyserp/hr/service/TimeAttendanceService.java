package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.hr.dao.TimeAttendanceDao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

/**
 *
 * @author masum
 */ 
@Service
public class TimeAttendanceService {

    private static final Logger logger = LoggerFactory.getLogger(TimeAttendanceService.class);

    @Autowired
    private TimeAttendanceDao timeAttendanceDao;

    @Autowired
    private CommonService commonService;
 
    public AppResponse approvalRegister(Map<String, Object> params) {

        long startTime = Calendar.getInstance().getTimeInMillis();

        try {

            List<Map<String, Object>> rows = timeAttendanceDao.requisationApproval(params);
            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, rows);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_1103"));
            } catch (Exception ex) {
                throw new Exception("JSON_EXCEPTION", ex);
            }
            return AppResponse.build(HttpStatus.OK).body(result).message("OK");
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(null).message(ex.getMessage());
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :"
                    + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

}
