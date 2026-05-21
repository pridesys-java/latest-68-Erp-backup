/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrBanksalaryExc;
import com.pridesyserp.hr.jpa.entity.HrBanksalaryExcMst;
import com.pridesyserp.hr.service.HR1130Service;
import java.util.List;
import java.util.Map;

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
 * HR_1130 Payment distribution policy setup
 */
@RestController(value = "Hr1130Controller")
@RequestMapping(value = {"/hr/hr1130"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1130Controller extends BaseController {

    @Autowired
    HR1130Service service;
    
    
     @RequestMapping("/save-hr-emp-exitchecklist")
    public AppResponse saveHrEmpExitchecklist(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveHrEmpExitchecklist(data));
    }
 
}
