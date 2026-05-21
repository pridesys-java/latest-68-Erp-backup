package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.TimeAttendanceService;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author masum
 */
@RestController
@RequestMapping(value = "/hr/HR_1103", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
public class TimeAttendanceController {

    private static final Logger logger = LoggerFactory.getLogger(TimeAttendanceController.class);

    @Autowired
    private TimeAttendanceService timeAttendanceService;

    @RequestMapping("/approve")
    public AppResponse approvalRegister(@RequestBody Map<String, Object> params) {

        return timeAttendanceService.approvalRegister(params);

    }

}
