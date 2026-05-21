/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.jpa.entity.HrEmpTransport;
import com.pridesyserp.hr.service.HR1149Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * Manual Attendance Register(Hourly) ( HR_1149)
 */
@RestController(value = "Hr1149Controller")
@RequestMapping(value = {"/hr/hr1149"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1149Controller extends BaseController {

    @Autowired
    HR1149Service service;

    @RequestMapping("/save-attendance")
    public AppResponse save(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

   
   
}
