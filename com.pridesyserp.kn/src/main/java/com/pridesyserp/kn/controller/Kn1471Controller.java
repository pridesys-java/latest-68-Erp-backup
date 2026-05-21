package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1471Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrPi;
import com.pridesyserp.kn.jpa.entity.GrPidtl;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/kn/kn1471"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1471Controller extends BaseController{

    @Autowired
    KN1471Service service;

        @RequestMapping("/gr-pi-single")
    public AppResponse grPiSingle(@RequestBody GrPi data){
        return AppResponse.build(HttpStatus.OK).body(service.grPiSingle(data));
    }

        @RequestMapping("/gr-pidtl-list")
    public AppResponse grPidtlList(@RequestBody List<GrPidtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grPidtlList(data));
    }

    //#API_SECTION#


} 
