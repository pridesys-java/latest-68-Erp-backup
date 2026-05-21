/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.service.IN1113Service;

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
 * @author LENOVO
 */
@RestController(value = "In1113Controller")
@RequestMapping(value = {"/in/in1113"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1113Controller extends BaseController {

    @Autowired
    IN1113Service service;

    @RequestMapping("/save-pur-req")
    public AppResponse saveInPurreq(@RequestBody Map<String, Object> request) {
        return service.saveInPurreq(request);
    }
    
     @RequestMapping("/update-preq-stat")
    public AppResponse updateReqStat(@RequestBody InPurreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateReqStat(data));
    }

    @RequestMapping("/remove-preq")
    public AppResponse delete(
            @RequestParam("PREQ_NO") Long reqNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePreq(reqNo));
    }
    
     @RequestMapping("/proc-approval")
    public AppResponse procApproval(@RequestBody InPurreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.procApproval(data));
    }

}
