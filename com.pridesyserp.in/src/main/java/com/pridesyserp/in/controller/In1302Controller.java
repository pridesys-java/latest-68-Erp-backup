package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1302Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

/**
 * @author ASIF AHMED (08-Mar-2022)
 * IN_1302 controller
 */
@RestController(value = "In1302Controller")
@RequestMapping(value = {"/in/in1302"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1302Controller extends BaseController{
    
    @Autowired
    IN1302Service service;

    @RequestMapping("/proc-pur-status-update")
    public AppResponse procPurStatusUpdate(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procPurStatusUpdate(data));
    }



}
