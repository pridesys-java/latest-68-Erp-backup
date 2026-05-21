/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HRDashBoard;
import com.pridesyserp.hr.service.HRDashBoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "HrDashBoardController")
@RequestMapping(value = {"/hr/dashboard"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class HrDashBoardController extends BaseController {

    @Autowired
    HRDashBoardService service;

    @RequestMapping("/func-get-weekly-ot-hour")
    public AppResponse funcGetWeeklyOTHour(@RequestBody HRDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetWeeklyOTHour(data));
    }

    @RequestMapping("/func-get-total-emp")
    public AppResponse funcGetTotalEmp(@RequestBody HRDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetTotalEmp(data));
    }

    @RequestMapping("/func-get-absent")
    public AppResponse funcGetAbsent(@RequestBody HRDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetAbsent(data));
    }

    @RequestMapping("/func-get-professional-increment")
    public AppResponse funcGetProfessionalIncrement(@RequestBody HRDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetProfessionalIncrement(data));
    }

    @RequestMapping("/func-get-manpower-strength")
    public AppResponse funcGetManPowerStrength(@RequestBody HRDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetManPowerStrength(data));
    }

}
