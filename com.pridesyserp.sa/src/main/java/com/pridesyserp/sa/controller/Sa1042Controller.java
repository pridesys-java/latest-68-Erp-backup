/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaCompanyInsurance;
import com.pridesyserp.sa.service.SA1042Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1042Controller")
@RequestMapping(value = {"/sa/sa1042"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1042Controller extends BaseController{
    
    @Autowired
    SA1042Service service;

    @RequestMapping("/save-sacompanyinsurance")
    public AppResponse save(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaCompanyInsurance(data));
    }
    @RequestMapping("/remove-sacompanyinsurance")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
    
}
