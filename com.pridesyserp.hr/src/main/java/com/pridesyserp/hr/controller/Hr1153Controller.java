/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import com.pridesyserp.hr.jpa.entity.HrAttnReqMst;
import com.pridesyserp.hr.service.HR1153Service;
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
@RestController(value = "Hr1153Controller")
@RequestMapping(value = {"/hr/hr1153"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1153Controller extends BaseController {    
    @Autowired
    HR1153Service service;

    @RequestMapping("/save-attendance-requisation")
    public AppResponse saveBillPol(@RequestBody HrAttnReqMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAttnReqMst(data));
    }    
    
       
    @RequestMapping("/remove-attendance-requisation")
    public AppResponse delete(@RequestParam("ATTN_REQMST_NO") Long mstNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(mstNo));
    }
  
     @RequestMapping("/proc-populated-attn-req")
    public AppResponse processPopulateAttnReq(@RequestBody HrAttnReq data) {
        return AppResponse.build(HttpStatus.OK).body(service.processPopulateAttnReq(data));
    }
}
