package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1219Service; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.jpa.entity.HrPensionBankBranch;


@RestController
@RequestMapping(value = {"/hr/hr1219"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1219Controller extends BaseController{

    @Autowired
    HR1219Service service;

    @RequestMapping("/save-hrpensionbank")
    public AppResponse save(@RequestBody HrPensionBank data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionBankSave(data));
    }
    @RequestMapping("/remove-hrpensionbank")
    public AppResponse delete(@RequestBody HrPensionBank data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    @RequestMapping("/remove-hrpensionbankbranch")
    public AppResponse delete(@RequestBody HrPensionBankBranch data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    //#API_SECTION#

} 
