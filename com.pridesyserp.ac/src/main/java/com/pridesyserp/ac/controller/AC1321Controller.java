/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcMultiCurrencySetup;
import com.pridesyserp.ac.service.AC1321Service;
import com.pridesyserp.core.model.AppResponse;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Ac1321Controller")
@RequestMapping(value = {"/ac/ac1321"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1321Controller extends BaseController{
    
    @Autowired
    AC1321Service service;

    @RequestMapping("/save-acmulticurrencysetup")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAcMultiCurrencySetup(data));
    }
    @RequestMapping("/remove-acmulticurrencysetup")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
}
