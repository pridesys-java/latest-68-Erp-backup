package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1412Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrCommPo;
import com.pridesyserp.kn.jpa.entity.GrCommPosizedtl;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/kn/kn1412"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1412Controller extends BaseController{

    @Autowired
    KN1412Service service;

        @RequestMapping("/gr-comm-po-single")
    public AppResponse grCommPoSingle(@RequestBody GrCommPo data){
        return AppResponse.build(HttpStatus.OK).body(service.grCommPoSingle(data));
    }

        @RequestMapping("/gr-comm-posizedtl-list")
    public AppResponse grCommPosizedtlList(@RequestBody List<GrCommPosizedtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grCommPosizedtlList(data));
    }

    //#API_SECTION#


} 
