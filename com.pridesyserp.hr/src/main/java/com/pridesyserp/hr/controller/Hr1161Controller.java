/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttnExceptionMst;
import com.pridesyserp.hr.service.HR1161Service;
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
 * @author LENOVO
 */
@RestController(value = "Hr1161Controller")
@RequestMapping(value = {"/hr/hr1161"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1161Controller extends BaseController {    
    @Autowired
    HR1161Service service;

    @RequestMapping("/save-attendance-exception")
    public AppResponse saveAttnExceptionMst(@RequestBody HrAttnExceptionMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAttnExceptionMst(data));
    }    
    
       
    @RequestMapping("/remove-attendance-exception")
    public AppResponse delete(@RequestParam("ATTN_EXCEPTION_MST_NO") Long mstNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(mstNo));
    }
  
    
}
