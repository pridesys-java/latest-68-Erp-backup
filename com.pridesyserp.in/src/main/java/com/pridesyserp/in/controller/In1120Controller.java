/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InGengatepass;
import com.pridesyserp.in.jpa.entity.InGengatepassdtl;
import com.pridesyserp.in.service.IN1120Service;
import java.util.List;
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
 * TS_GATE_PASS-(IN_1120)
 */
@RestController(value = "In1120Controller")
@RequestMapping(value = {"/in/in1120"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1120Controller extends BaseController {

    @Autowired
    IN1120Service service;

    @RequestMapping("/save-gen-gate-pass")
    public AppResponse saveLocation(@RequestBody Map<String, Object> data) {
        return service.saveLocation(data);
    }
    
     @RequestMapping("/save-gen-gate-pass-dtl")
    public AppResponse saveGengatepassdtl(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveGengatepassdtl(dataList));
    }
    
     @RequestMapping("/remove-gen-gate-pass")
    public AppResponse delete(
            @RequestParam("GENGATEPASS_NO") Long gatepasNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteGengatePass(gatepasNo));
    }
    
    
   

}

