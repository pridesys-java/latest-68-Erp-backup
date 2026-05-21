/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrEarnLeavePolicy;
import com.pridesyserp.hr.service.HR1165Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Hr1165Controller")
@RequestMapping(value = {"/hr/hr1165"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1165Controller extends BaseController{
    
    @Autowired
    HR1165Service service;

    @RequestMapping("/save-hrearnleavepolicy")
    public AppResponse save(@RequestBody List<HrEarnLeavePolicy> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    
}
