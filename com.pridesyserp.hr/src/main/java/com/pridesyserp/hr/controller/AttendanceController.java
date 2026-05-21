package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.service.AttendanceService;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author masum
 */
public class AttendanceController {

    Logger logger = LoggerFactory.getLogger(AttendanceController.class);

    @Autowired
    AuthService authService;

    @Autowired
    AttendanceService attendanceService;

    public AppResponse getAttendanceStatus(@RequestBody Map<String, Object> params) throws Exception {

        return attendanceService.getAttendanceStatus(params);
    }

    public AppResponse getMonthlyAttendance(@RequestBody Map<String, Object> params) throws Exception {

        return attendanceService.getMonthlyAttendance(params);
    }

    public AppResponse getLeaveAttendence(@RequestBody Map<String, Object> params) throws Exception {

        return attendanceService.getLeaveAttendence(params);

    }

}
