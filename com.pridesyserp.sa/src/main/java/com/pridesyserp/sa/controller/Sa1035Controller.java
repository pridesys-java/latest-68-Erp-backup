/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaFinancialPolicy;
import com.pridesyserp.sa.jpa.entity.SaTableWiseSequence;
import com.pridesyserp.sa.service.SA1035Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1035Controller")
@RequestMapping(value = {"/sa/sa1035"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1035Controller extends BaseController{
    
    @Autowired
    SA1035Service service;

    @RequestMapping("/save-financial-policy")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaTableWiseSequence(data));
    }
    @RequestMapping("/remove-financial-policy")
    public AppResponse delete(@RequestBody Map<String, Object> request) {
    	Long id = Long.parseLong((String) request.get("FINANCIAL_NO"));
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    @RequestMapping("/remove-financial-policy-dtl")
    public AppResponse deleteDtl(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteChild(id));
    }
    
}
