/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1215Dto;
import com.pridesyserp.hr.dto.HR1290Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionIncrement;
import com.pridesyserp.hr.service.HR1290Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Hr1290Controller")
@RequestMapping(value = {"/hr/hr1290"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1290Controller extends BaseController{
    
        
    @Autowired
    HR1290Service service;

    @RequestMapping("/save-hrpensionincrement")
    public AppResponse update(@RequestBody HR1290Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.update(data));
    }
    
    @RequestMapping("/remove-hrpensionincrement")
    public AppResponse delete(@RequestBody HrPensionIncrement data) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteHrPensionIncrement(data));
    }
    
    @RequestMapping("/remove-hrpensionincrementAll")
    public AppResponse delete(@RequestBody List<HrPensionIncrement> data) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteHrPensionIncrementAll(data));
    }
    
    @RequestMapping("/create-pensionincrementdel")
    public AppResponse pensionIncrementDel(@RequestBody List<HR1290Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.pensionIncrementDel(data));
    }
    
    @RequestMapping("/create-pensionincrementprocess")
    public AppResponse pensionIncrementProcess(@RequestBody List<HR1290Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.pensionIncrementProcess(data));
    }
}
