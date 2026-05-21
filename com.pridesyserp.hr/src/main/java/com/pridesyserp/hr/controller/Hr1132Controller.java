/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;


import com.pridesyserp.core.model.AppResponse;

import com.pridesyserp.hr.jpa.entity.HrMobileAllowProcess;
import com.pridesyserp.hr.service.HR1132Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1132  Mobile Allowance Process
 */
@RestController(value = "Hr1132Controller")
@RequestMapping(value = {"/hr/hr1132"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1132Controller extends BaseController {

    @Autowired
    HR1132Service service;

    @RequestMapping("/save-mobile-allowance")
    public AppResponse saveHealth(@RequestBody List<HrMobileAllowProcess> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMobileAllownce(dataList));
    }
    
    @RequestMapping("/process-mobile-allowance")
    public AppResponse processMobileAlloance(
            @RequestBody Map<String, Object> params
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.processMobileAllow(params));
    }

}
