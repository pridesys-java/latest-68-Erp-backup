/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InDistanceParameter;
import com.pridesyserp.in.service.IN1195Service;
import java.util.List;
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
 * IN_1195 Distance Parameter Setup
 */
@RestController(value = "In1195Controller")
@RequestMapping(value = {"/in/in1195"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1195Controller extends BaseController {

    @Autowired
    IN1195Service service;

    @RequestMapping("/save-distance-parameter")
    public AppResponse saveLoanDtl(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveDistanceParameter(dataList));
    }

}
