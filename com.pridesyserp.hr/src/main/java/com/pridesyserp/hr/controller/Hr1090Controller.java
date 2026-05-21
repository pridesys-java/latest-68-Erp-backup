/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLeavePayment;
import com.pridesyserp.hr.jpa.entity.HrLeavePaymentDtl;
import com.pridesyserp.hr.service.HR1090Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1090"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1090Controller extends BaseController{
    
    @Autowired
    HR1090Service service;
    
    @RequestMapping("/save-maternityleave")
    public AppResponse saveMaster(@RequestBody List<HrLeavePayment> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMaster(data));
    }
    
    
    @RequestMapping("/save-maternityleavedtl")
    public AppResponse Save(@RequestBody HrLeavePayment data) {
        return AppResponse.build(HttpStatus.OK).body(service.Save(data));
    }
    
    @RequestMapping("/remove-maternityleave")
    public AppResponse delete(@RequestBody HrLeavePayment data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
//    @RequestMapping("/remove-maternityleavedtl")
//    public AppResponse delete(@RequestBody HrLeavePaymentDtl data){
//        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
//    }

    
}
