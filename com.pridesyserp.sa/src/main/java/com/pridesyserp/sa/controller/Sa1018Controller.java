/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaMultiCurrencySetup;
import com.pridesyserp.sa.service.SA1018Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController(value = "Sa1018Controller")
@RequestMapping(value = {"/sa/sa1018"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1018Controller extends BaseController{
    
    @Autowired
    SA1018Service service;

    @RequestMapping("/save-samulticurrencysetup")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaMultiCurrencySetup(data));
    }
    @RequestMapping("/remove-samulticurrencysetup")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
    
}
