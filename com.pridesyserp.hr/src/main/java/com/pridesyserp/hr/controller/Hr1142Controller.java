/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrHourlypaymentpol;
import com.pridesyserp.hr.service.HR1142Service;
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
 * HR_1142 Hourly Payment Policy
 */
@RestController(value = "Hr1142Controller")
@RequestMapping(value = {"/hr/hr1142"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1142Controller extends BaseController {

    @Autowired
    HR1142Service service;

   

     @RequestMapping("/save-hourly-payment-pol")
    public AppResponse save(@RequestBody List<HrHourlypaymentpol> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }
}
