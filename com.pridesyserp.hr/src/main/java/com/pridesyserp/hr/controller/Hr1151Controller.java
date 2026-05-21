/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrElPayment;
import com.pridesyserp.hr.service.HR1151Service;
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
 * @author LENOVO
 */
@RestController(value = "Hr1151Controller")
@RequestMapping(value = {"/hr/hr1151"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1151Controller extends BaseController {

    @Autowired
    HR1151Service service;

    @RequestMapping("/save-leave-el-payment")
    public AppResponse saveHrLeaveopbal(@RequestBody List<HrElPayment> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

    //    
    @RequestMapping("/get-copy-one")
    public AppResponse getCopyOne(@RequestBody HrElPayment data) {
        return AppResponse.build(HttpStatus.OK).body(service.getCopyOne(data));
    }

}
