/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.service.HR1025Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1025 Monitoring & Approval
 */
@RestController(value = "Hr1025Controller")
@RequestMapping(value = {"/hr/hr1025"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1025Controller extends BaseController {

    @Autowired
    HR1025Service service;

    @RequestMapping("/save-attendance")
    public AppResponse save(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

       
    @RequestMapping("/remove-attendance")
    public AppResponse delete(@RequestParam("ATND_NO") Long attndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(attndNo));
    }
 
    @RequestMapping("/proc-pre-query")
    public AppResponse savePayrollElement(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.procPreQuery(data));
    }
}
