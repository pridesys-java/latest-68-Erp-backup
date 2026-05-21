/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HrConfigDto;
//import com.pridesyserp.hr.jpa.entity.HrConfig;

import com.pridesyserp.hr.service.HR1082Service;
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
 * HR_1082 Configuration
 */
@RestController(value = "Hr1082Controller")
@RequestMapping(value = {"/hr/hr1082"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1082Controller extends BaseController {

    @Autowired
    HR1082Service service;

  
      @RequestMapping("/save-config")
    public AppResponse save(@RequestBody HrConfigDto dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveConfigData(dataList));
    }
    
     @RequestMapping("/save-emp-type")
    public AppResponse SaveEmpType(@RequestBody List<HrConfigDto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.SaveEmpType(dataList));
    }
    
}
