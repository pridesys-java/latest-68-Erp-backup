/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1286Dto;
import com.pridesyserp.hr.dto.HR1289Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.service.HR1286Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Hr1286Controller")
@RequestMapping(value = {"/hr/hr1286"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1286Controller extends BaseController{
    
    @Autowired
    HR1286Service service;

    @RequestMapping("/save-hrbillpayment")
    public AppResponse save(@RequestBody List<HrPensionTran> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    
    @RequestMapping("/create-hrbillpayment")
    public AppResponse createBillPayment(@RequestBody List<HR1286Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.createBillPayment(data));
    }
    

    
//    @RequestMapping("/remove-hrbillpayment")
//    public AppResponse delete(@RequestBody Long id) {
//        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
//    }
    
}
