/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1007Dto;
import com.pridesyserp.hr.jpa.entity.HrLoanCollection;
import com.pridesyserp.hr.jpa.entity.HrLoanadv;
import com.pridesyserp.hr.service.HR1007Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1007 loan /Advance 
 */
@RestController(value = "Hr1007Controller")
@RequestMapping(value = {"/hr/hr1007"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1007Controller extends BaseController {

    @Autowired
    HR1007Service service;

    @RequestMapping("/save-loan-adv")
    public AppResponse save(@RequestBody HrLoanadv data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanAdv(data));
    }
    
     @RequestMapping("/remove-loan-adv")
    public AppResponse delete(@RequestParam("LOANADV_NO") Long loanAdvNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(loanAdvNo));
    }
    
    @RequestMapping("/create-instalment")
    public AppResponse createInstalment(@RequestBody HR1007Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.createInstalment(data));
    }

    @RequestMapping("/close-calculation")
    public AppResponse closeCalculation(@RequestBody HR1007Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.closeCalculation(data));
    }   
    
    @RequestMapping("/close-calculation-prl")
    public AppResponse closeCalculationPrl(@RequestBody HR1007Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.closeCalculationPrl(data));
    }  
    
    @RequestMapping("/save-second-instalment") 
    public AppResponse SecondInstalment(@RequestBody HrLoanCollection data){
        return AppResponse.build(HttpStatus.OK).body(service.SecondInstalment(data));
    }

    @RequestMapping("/save-collection") 
    public AppResponse Collection(@RequestBody HrLoanCollection data){
        return AppResponse.build(HttpStatus.OK).body(service.Collection(data));
    }
    
    @RequestMapping("/save-forward-prl") 
    public AppResponse ForwardPrl(@RequestBody HrLoanCollection data){
        return AppResponse.build(HttpStatus.OK).body(service.ForwardPrl(data));
    }
    //#API_SECTION#

}
