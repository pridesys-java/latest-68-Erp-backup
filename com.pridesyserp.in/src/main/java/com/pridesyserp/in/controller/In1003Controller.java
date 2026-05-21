/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.service.IN1003Service;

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
 * IN_1003 Purchase Requisition Approval
 */
@RestController(value = "In1003Controller")
@RequestMapping(value = {"/in/in1003"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1003Controller extends BaseController {

    @Autowired
    IN1003Service service;

    @RequestMapping("/save-direct-approval")
    public AppResponse saveDirectApproval(@RequestBody InPurreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveDirectApproval(data));
    }
    
    @RequestMapping("/save-status-update")
    public AppResponse saveStatusUpdate(@RequestBody InPurreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveStatusUpdate(data));
    }
    
    @RequestMapping("/save-pur-req-approval")
    public AppResponse savePurReqApproval(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePurReqApproval(data));
    }

    @RequestMapping("/proc-get-pur-status")
    public AppResponse procGetPurStatus(@RequestBody InPurreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetPurStatus(data));
    }
    
}
