/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrOthallowded;
import com.pridesyserp.hr.service.HR1079Service;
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
 * HR_1079 Other Allowance & Deduction
 */
@RestController(value = "Hr1079Controller")
@RequestMapping(value = {"/hr/hr1079"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1079Controller extends BaseController {

    @Autowired
    HR1079Service service;
    

    @RequestMapping("/save-other-allowance")
    public AppResponse save( @RequestBody HrOthallowded data) {
      return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
      
    @RequestMapping("/remove-other-allowance")
    public AppResponse delete(@RequestParam("OTHALLDED_NO") Long othAllDedNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(othAllDedNo));
    }
}