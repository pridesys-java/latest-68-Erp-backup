package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1410Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.SlPi;
import com.pridesyserp.kn.jpa.entity.SlTermsetup;
import com.pridesyserp.kn.jpa.entity.SlPiterm;
//#IMPORT_SECTION#




@RestController
@RequestMapping(value = {"/kn/kn1410"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1410Controller extends BaseController{

    @Autowired
    KN1410Service service;

        @RequestMapping("/sl-pi-single")
    public AppResponse slPiSingle(@RequestBody SlPi data){
        return AppResponse.build(HttpStatus.OK).body(service.slPiSingle(data));
    }

        @RequestMapping("/sl-termsetup-list")
    public AppResponse slTermsetupList(@RequestBody List<SlTermsetup> data){
        return AppResponse.build(HttpStatus.OK).body(service.slTermsetupList(data));
    }

        @RequestMapping("/sl-piterm-list")
    public AppResponse slPitermList(@RequestBody List<SlPiterm> data){
        return AppResponse.build(HttpStatus.OK).body(service.slPitermList(data));
    }

    //#API_SECTION#



} 
