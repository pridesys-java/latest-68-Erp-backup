package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1032Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.KnConfig;



@RestController
@RequestMapping(value = {"/kn/kn1032"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1032Controller extends BaseController{

    @Autowired
    KN1032Service service;

        @RequestMapping("/kn-config-single")
    public AppResponse knConfigSingle(@RequestBody KnConfig data){
        return AppResponse.build(HttpStatus.OK).body(service.knConfigSingle(data));
    }

//        @RequestMapping("/kn-config-single")
//    public AppResponse knConfigSingle(@RequestBody GrConfig data){
//        return AppResponse.build(HttpStatus.OK).body(service.knConfigSingle(data));
//    }
//
//        @RequestMapping("/kn-config-single")
//    public AppResponse knConfigSingle(@RequestBody KnConfig data){
//        return AppResponse.build(HttpStatus.OK).body(service.knConfigSingle(data));
//    }

    //#API_SECTION#



} 
