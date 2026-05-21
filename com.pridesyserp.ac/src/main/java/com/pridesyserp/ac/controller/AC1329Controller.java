/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1321Service;
import com.pridesyserp.ac.service.AC1329Service;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController(value = "Ac1329Controller")
@RequestMapping(value = {"/ac/ac1329"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1329Controller extends BaseController{
    
    @Autowired
    AC1329Service service;

    @RequestMapping("/save-acbudgetpayment")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAcBudgetPayment(data));
    }
    
}
