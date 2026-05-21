/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcBudgetsetup;
import com.pridesyserp.ac.service.AC1044Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@RestController(value = "Ac1044Controller")
@RequestMapping(value = {"/ac/ac1044"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1044Controller extends BaseController{
    
    @Autowired
    AC1044Service service;  
   
     @RequestMapping("/save-budget-setup")
    public AppResponse save(@RequestBody List<AcBudgetsetup> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    
}
