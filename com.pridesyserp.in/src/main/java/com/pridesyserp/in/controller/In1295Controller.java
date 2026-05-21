package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.service.IN1295Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

/**
 * @author ASIF AHMED (31-Jan-2022)
 * IN_1295 controller
 */
@RestController(value = "In1295Controller")
@RequestMapping(value = {"/in/in1295"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1295Controller extends BaseController{
    
    @Autowired
    IN1295Service service;

    @RequestMapping("/save-requisition-approval")
    public AppResponse saveReq(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveReq(data));
    }

    @RequestMapping("/proc-pur-status-update")
    public AppResponse procGetPurStatus(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetPurStatusUpdate(data));
    }
    


}
