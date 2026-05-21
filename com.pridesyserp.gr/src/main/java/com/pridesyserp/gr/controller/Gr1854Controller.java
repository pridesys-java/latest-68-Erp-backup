package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1854Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrOrdercountrydtl;
import com.pridesyserp.gr.jpa.entity.GrOrderdtl;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/gr/gr1854"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1854Controller extends BaseController{

    @Autowired
    GR1854Service service;

        @RequestMapping("/gr-ordercountrydtl-list")
    public AppResponse grOrdercountrydtlList(@RequestBody List<GrOrdercountrydtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrdercountrydtlList(data));
    }

        @RequestMapping("/gr-orderdtl-single")
    public AppResponse grOrderdtlSingle(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderdtlSingle(data));
    }

    //#API_SECTION#


} 
