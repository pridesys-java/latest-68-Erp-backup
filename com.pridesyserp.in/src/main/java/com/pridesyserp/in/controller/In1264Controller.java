package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.in.service.IN1257Service;
import com.pridesyserp.in.service.IN1264Service;

import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.in.jpa.entity.InEmpwiseCsItemcat;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/in/in1264"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1264Controller extends BaseController{

    @Autowired
    IN1264Service service;

    @RequestMapping("/in-suppoff-status-upd")
    public AppResponse inSuppoffStatusUpd(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inSuppoffStatusUpd(data));
    }

} 
