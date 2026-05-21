/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.HRDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "HRController")
@RequestMapping(value = {"/ba/hr"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class HRController extends BaseController {

    private final String HR_9911 = "/HR_9911";
    private final String HR_9912 = "/HR_9912";
    private final String HR_9913 = "/HR_9913";

    HRDao dao;

    @Autowired
    public HRController(HRDao _dao) {
        dao = _dao;
    }

    @RequestMapping(HR_9911)
    public AppResponse getAttendanceStatus(@RequestParam(value = KEY.PERIOD_DATE) String date,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getAttendanceStatus(date, companyNo));
    }

    @RequestMapping(HR_9912)
    public AppResponse getMonthlyAttendance(@RequestParam(value = KEY.PERIOD_DATE) String date,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMonthlyAttendance(date, companyNo));
    }
    @RequestMapping(HR_9913)
    public AppResponse getLeaveAttendence(@RequestParam(value = KEY.PERIOD_DATE) String date,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getLeaveAttendence(date, companyNo));
    }

}
