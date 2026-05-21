/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1139Dto;
import com.pridesyserp.hr.service.HR1139Service;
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
 * HR_1139 Increment--1
 */
@RestController(value = "Hr1139Controller")
@RequestMapping(value = {"/hr/hr1139"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1139Controller extends BaseController {

    @Autowired
    HR1139Service service;

    
    
    @RequestMapping("/process-pre-delete")
    public AppResponse processPreDelete(@RequestBody HR1139Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.processPreDelete(data));
    }

    @RequestMapping("/process-post-delete")
    public AppResponse processPostDelete(@RequestBody HR1139Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.processPostDelete(data));
    }
    
     @RequestMapping("/process-apply-def-increment")
    public AppResponse processApplyDeffIncrement(@RequestBody List<HR1139Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processApplyDeffIncrement(dataList));
    }
}
