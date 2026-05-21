/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurgroupDtl;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.in.service.IN1316Service;
import java.util.List;

/**
 *
 * IN_1315
 */
@RestController(value = "In1316Controller")
@RequestMapping(value = {"/in/in1316"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1316Controller extends BaseController {

    @Autowired
    IN1316Service service;

    @RequestMapping("/update")
    public AppResponse save(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    @RequestMapping("/delete")
    public AppResponse delete(@RequestBody InPurgroupDtl inPurgroupDtl) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(inPurgroupDtl));
    }
    
}
