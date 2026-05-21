package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.KnDemand;
import com.pridesyserp.kn.service.KN1406Service; 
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
@RequestMapping(value = {"/kn/kn1406"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1406Controller extends BaseController{

    @Autowired
    KN1406Service service;

        @RequestMapping("/kn-demand-single")
    public AppResponse grFabyarndemandSingle(@RequestBody KnDemand data){
        return AppResponse.build(HttpStatus.OK).body(service.grFabyarndemandSingle(data));
    }

    //#API_SECTION#

} 
