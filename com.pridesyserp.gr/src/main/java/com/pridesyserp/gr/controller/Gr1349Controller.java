package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.service.GR1349Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrOrderaccsizedtl;



@RestController
@RequestMapping(value = {"/gr/gr1349"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1349Controller extends BaseController{

    @Autowired
    GR1349Service service;

        @RequestMapping("/gr-orderaccsizedtl-list")
    public AppResponse grOrderaccsizedtlList(@RequestBody List<GrOrderaccsizedtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccsizedtlList(data));
    }

        @RequestMapping("/gr-orderacc-list")
    public AppResponse grOrderaccList(@RequestBody List<GrOrderacc> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccList(data));
    }

    //#API_SECTION#


} 
