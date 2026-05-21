 
package com.pridesyserp.hr.service;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.hr.dao.AttendanceDao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author masum
 */
@Service
public class AttendanceService {

    Logger logger = LoggerFactory.getLogger(AttendanceService.class);

    @Autowired
    AuthService authService;

    @Autowired
    private AttendanceDao attendanceDao;

    @Autowired
    private CommonService commonService;

    public AppResponse getAttendanceStatus(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();

        try {

            Map<String, Object> row = attendanceDao.getAttendanceStatus(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_9911"));

            } catch (JSONException e) {
                logger.info("JSON_EXCEPTION " + e.getMessage());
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

    public AppResponse getMonthlyAttendance(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();

        try {

            List<Map<String, Object>> row = attendanceDao.getMonthlyAttendance(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_9912"));

            } catch (JSONException e) {
                logger.info("JSON_EXCEPTION " + e.getMessage());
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

    public AppResponse getLeaveAttendence(Map<String, Object> params) throws Exception {

        long startTime = Calendar.getInstance().getTimeInMillis();
        try {

            List<Map<String, Object>> row = attendanceDao.getLeaveAttendence(params);

            Map<String, Object> result = new HashMap<>();
            try {
                result.put(KEY.DATA, row);
                result.put(KEY.META_DATA, commonService.getMenuPath("HR_9913"));

            } catch (JSONException e) {
                logger.info("JSON_EXCEPTION " + e.getMessage());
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
