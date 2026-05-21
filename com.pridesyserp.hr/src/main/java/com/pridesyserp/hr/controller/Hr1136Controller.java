/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR136Dto;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.service.HR1136Service;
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
 * HR_1136 Transfer and  Promotion
 */
@RestController(value = "Hr1136Controller")
@RequestMapping(value = {"/hr/hr1136"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1136Controller extends BaseController {

    @Autowired
    HR1136Service service;

    @RequestMapping("/save-transfer")
    public AppResponse save(@RequestBody HR136Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveProcessTransfer(data));
    }

//    @RequestMapping("/save-transfer")
//    public AppResponse saveTransfer(@RequestBody HrTransfer data) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveTransfer(data));
//    }
    
    @RequestMapping("/remove-transfer")
   public AppResponse processdelete(@RequestBody List<HrTransfer> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processDelete(dataList));
    }
    
  
    
     @RequestMapping("/get-validation")
    public AppResponse getValidationIncrRecord(@RequestBody HrTransfer data) {
        return AppResponse.build(HttpStatus.OK).body(service.getValidationIncrRecord(data));
    }
    
     
}
