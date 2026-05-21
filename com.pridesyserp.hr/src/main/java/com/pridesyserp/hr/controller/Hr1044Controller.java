/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSaleffecttypesetup;
import com.pridesyserp.hr.jpa.entity.HrSalfactor;
import com.pridesyserp.hr.service.HR1044Service;
import java.util.List;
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
 * @author LENOVO
 */
@RestController(value = "Hr1044Controller")
@RequestMapping(value = {"/hr/hr1044"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1044Controller extends BaseController {    
    @Autowired
    HR1044Service service;

    @RequestMapping("/save-salary-formula-set-up")
    public AppResponse saveBillPol(@RequestBody HrSaleffecttypesetup data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaleffecttypesetup(data));
    }    
    
       
    @RequestMapping("/remove-salary-formula-set-up")
    public AppResponse delete(@RequestParam("SALEFFECTTYPESETUP_NO") Long setUpNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(setUpNo));
    }
    
     @RequestMapping("/save-sal-factor")
    public AppResponse saveSalFactors(@RequestBody List<HrSalfactor> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSalFactors(dataList));
    }

  
    
}
