/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrBillPol;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.service.HR1154Service;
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
@RestController(value = "Hr1154Controller")
@RequestMapping(value = {"/hr/hr1154"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1154Controller extends BaseController {    
    @Autowired
    HR1154Service service;

    @RequestMapping("/save-bill-allowance")
    public AppResponse saveBillPol(@RequestBody HrElementPolMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBillPol(data));
    }    
    
       
    @RequestMapping("/remove-bill-allowance")
    public AppResponse delete(@RequestParam("ELEMENT_POL_MST_NO") Long billPollNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(billPollNo));
    }
  
    
}
