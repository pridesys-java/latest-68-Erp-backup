package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1373Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrDyeingjob;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/kn/kn1373"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1373Controller extends BaseController{

    @Autowired
    KN1373Service service;

        @RequestMapping("/gr-dyeingjob-single")
    public AppResponse grDyeingjobSingle(@RequestBody GrDyeingjob data){
        return AppResponse.build(HttpStatus.OK).body(service.grDyeingjobSingle(data));
    }

    //#API_SECTION#

} 
