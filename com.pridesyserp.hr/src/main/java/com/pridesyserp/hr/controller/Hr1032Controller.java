/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1139Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.service.HR1032Service;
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
 * Increment HR_1032
 */
@RestController(value = "Hr1032Controller")
@RequestMapping(value = {"/hr/hr1032"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1032Controller extends BaseController {

    @Autowired
    HR1032Service service;

     
    @RequestMapping("/process-remove")
    public AppResponse proceDelete(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.procDelete(dataList));
    }


    
     @RequestMapping("/save-increment")
    public AppResponse saveremoveIncrement(@RequestBody List<HrIncrement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveremoveIncrement(dataList));
    }
    
     @RequestMapping("/process-apply-def-increment")
    public AppResponse processApplyDefIncrement(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processApplyDefIncrement(dataList));
    }
    
    @RequestMapping("/process-mass-remove")
    public AppResponse processMassDelete(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processMassDelete(dataList));
    }
    
     @RequestMapping("/process-apply-increment")
    public AppResponse processApplyIncrement(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processApplyIncrement(dataList));
    }
    
    @RequestMapping("/get-increment-list")
     public AppResponse getIncrementList(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.getIncrementList(dataList));
    }
}
