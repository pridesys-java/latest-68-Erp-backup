package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.in.service.IN1257Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 

@RestController
@RequestMapping(value = {"/in/in1257"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1257Controller extends BaseController{

    @Autowired
    IN1257Service service;

    @RequestMapping("/in-empwise-cs-itemcat")
    public AppResponse inEmpwiseCsItemcat(@RequestBody List<Map<String, Object>> data){
        return AppResponse.build(HttpStatus.OK).body(service.inEmpwiseCsItemcat(data));
    }
} 
