
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaBmPeriod;
import com.pridesyserp.sa.service.SA1002Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController(value = "Sa1002Controller")
@RequestMapping(value = {"/sa/sa1002"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1002Controller extends BaseController{
    
    @Autowired
    SA1002Service service;

    @RequestMapping("/save-bmperiod")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBmPeriod(data));
    }
    @RequestMapping("/remove-bmperiod")
    public AppResponse delete(@RequestBody SaBmPeriod data) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
    
}
