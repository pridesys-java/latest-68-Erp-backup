package com.pridesyserp.in.controller;


import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1311Service;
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
 * IN_1296 controller
 */
@RestController(value = "In1311Controller")
@RequestMapping(value = {"/in/in1311"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1311Controller extends BaseController{
    
    @Autowired
    IN1311Service service;


    @RequestMapping("/proc-pur-update-status")
    public AppResponse procGetPurStatus(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetPurUpdateStatus(data));
    }



}
