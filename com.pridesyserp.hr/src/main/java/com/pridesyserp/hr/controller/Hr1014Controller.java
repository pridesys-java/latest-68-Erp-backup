/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.service.HR1014Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * 
 * Approval_HR_1014
 */
@RestController(value = "Hr1014Controller")
@RequestMapping(value = {"/hr/hr1014"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1014Controller extends BaseController {

    @Autowired
    HR1014Service service;

    @RequestMapping("/update-leave-tran")
    public AppResponse saveLeaveTrn(@RequestBody List<HrLeavetran> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.updateLeaveTran(dataList));
    }
     @RequestMapping("/update-leave-status")
    public AppResponse save(@RequestBody List<HrLeavetran> data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateLeaveStatus(data));
    }

}
