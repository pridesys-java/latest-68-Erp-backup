package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1323Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrOrderacc;



@RestController
@RequestMapping(value = {"/gr/gr1323"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1323Controller extends BaseController{

    @Autowired
    GR1323Service service;

        @RequestMapping("/gr-orderacc-single")
    public AppResponse grOrderaccSingle(@RequestBody GrOrderacc data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccSingle(data));
    }

        @RequestMapping("/gr-orderacc-color-single")
    public AppResponse grOrderaccColorSingle(@RequestBody GrOrderacc data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccColorSingle(data));
    }

    //#API_SECTION#


} 
