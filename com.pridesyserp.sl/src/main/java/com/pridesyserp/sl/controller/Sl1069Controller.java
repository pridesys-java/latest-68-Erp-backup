/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
import com.pridesyserp.sl.service.SL1069Service;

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
@RestController(value = "Sl1069Controller")
@RequestMapping(value = {"/sl/sl1069"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1069Controller extends BaseController {

    @Autowired
    SL1069Service service;

    @RequestMapping("/save-cust-type")
    public AppResponse saveSlCusttype(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlCusttype(data));
    }
    
     @RequestMapping("/remove-customer")
    public AppResponse delete(@RequestParam("CUSTTYPE_NO") Long custypeNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteCustype(custypeNo));
    }
    
   
   

   
}
