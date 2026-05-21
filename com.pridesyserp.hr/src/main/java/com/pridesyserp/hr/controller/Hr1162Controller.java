/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSpealldedGroup;
import com.pridesyserp.hr.jpa.entity.HrSpealldeddtlGroup;
import com.pridesyserp.hr.service.HR1162Service;

import java.util.Map;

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
@RestController(value = "Hr1162Controller")
@RequestMapping(value = {"/hr/hr1162"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1162Controller extends BaseController {

    @Autowired
    HR1162Service service;

   
     @RequestMapping("/save-special-allwance-deduction")
    public AppResponse saveSpecialAllowanceDeduction(@RequestBody Map<String, Object> request) {
        return service.saveSpecialAllowanceDeduction(request);
    }    
    //    
    @RequestMapping("/get-copy-one")
    public AppResponse getCopyOne(@RequestBody HrSpealldeddtlGroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.getCopyOne(data));
    }
    
        @RequestMapping("/remove-all")
    public AppResponse procDelete(@RequestParam("SPALLDED_GROUP_NO") Long spalledGroupNo) {
        return AppResponse.build(HttpStatus.OK).body(service.procDelete(spalledGroupNo));
    }
    
    
      @RequestMapping("/remove-special-allwance-deduction")
    public AppResponse delete(@RequestParam("SPALLDED_GROUP_NO") Long spalledGroupNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(spalledGroupNo));
    }
  

}
