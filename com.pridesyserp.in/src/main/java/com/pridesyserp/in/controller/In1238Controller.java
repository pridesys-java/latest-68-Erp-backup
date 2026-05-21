/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemLoad;
import com.pridesyserp.in.service.IN1238Service;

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
@RestController(value = "In1238Controller")
@RequestMapping(value = {"/in/in1238"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1238Controller extends BaseController {

    @Autowired
    IN1238Service service;

    @RequestMapping("/save-item")
	public AppResponse saveItemLoad(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemLoad(data));
    }
   

    @RequestMapping("/remove-item")
    public AppResponse delete(
            @RequestParam("LOAD_NO") Long loanNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(loanNo));
    }
    
    

}
