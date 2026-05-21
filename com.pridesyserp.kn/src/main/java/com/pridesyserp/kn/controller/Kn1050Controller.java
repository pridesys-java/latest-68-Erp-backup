package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1050Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrBuyerstyle;



@RestController
@RequestMapping(value = {"/kn/kn1050"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1050Controller extends BaseController{

    @Autowired
    KN1050Service service;

        @RequestMapping("/gr-buyerstyle-list")
    public AppResponse grBuyerstyleList(@RequestBody List<GrBuyerstyle> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBuyerstyleList(data));
    }

        @RequestMapping("/gr-buyerstyle-single")
    public AppResponse grBuyerstyleSingle(@RequestBody GrBuyerstyle data){
        return AppResponse.build(HttpStatus.OK).body(service.grBuyerstyleSingle(data));
    }

    //#API_SECTION#


} 
