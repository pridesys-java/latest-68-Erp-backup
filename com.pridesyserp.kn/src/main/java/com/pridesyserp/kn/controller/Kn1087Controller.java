package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1087Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrOrderaccsizedtl;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/kn/kn1087"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1087Controller extends BaseController{

    @Autowired
    KN1087Service service;

        @RequestMapping("/gr-orderaccsizedtl-list")
    public AppResponse grOrderaccsizedtlList(@RequestBody List<GrOrderaccsizedtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccsizedtlList(data));
    }

    //#API_SECTION#

} 
