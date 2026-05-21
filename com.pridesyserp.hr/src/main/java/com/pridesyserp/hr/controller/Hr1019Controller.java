/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSpeallded;
import com.pridesyserp.hr.service.HR1019Service;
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
 * Salary Allowance and Deduction
 */
@RestController(value = "Hr1019Controller")
@RequestMapping(value = {"/hr/hr1019"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1019Controller extends BaseController {

   @Autowired HR1019Service service;
    

    @RequestMapping("/save-allowance-deduction")
    public AppResponse save( @RequestBody HrSpeallded data) {
      return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
      
    
    @RequestMapping("/remove-allowance-deduction")
    public AppResponse delete(@RequestParam("SPALLDED_NO") Long spallededNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(spallededNo));
    }
    
   
}