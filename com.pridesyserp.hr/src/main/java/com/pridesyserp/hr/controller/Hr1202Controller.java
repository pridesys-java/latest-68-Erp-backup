package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.dto.HR1202Dto;
import com.pridesyserp.hr.service.HR1202Service; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.jpa.entity.HrPensionTranLoanInfo;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/hr/hr1202"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1202Controller extends BaseController{

    @Autowired
    HR1202Service service;

    @RequestMapping("/save-hrpensiontran")
    public AppResponse hrPensionTran(@RequestBody HrPensionTran data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionTran(data));
    }
    
    @RequestMapping("/remove-hrpensiontran")
    public AppResponse delete(@RequestBody HrPensionTran data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
    @RequestMapping("/remove-hrpensiontraninfo")
    public AppResponse delete(@RequestBody HrPensionTranLoanInfo data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    
    @RequestMapping("/create-submit")
    public AppResponse submit(@RequestBody List<HR1202Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.submit(data));
    }
    
    @RequestMapping("/create-pensionpayment")
    public AppResponse pensionPayment(@RequestBody List<HR1202Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.pensionPayment(data));
    }
    //#API_SECTION#

} 
