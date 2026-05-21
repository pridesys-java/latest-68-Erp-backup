package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1234Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetval;
import com.pridesyserp.gr.jpa.entity.GrOrderbudget;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtlPo;
import com.pridesyserp.gr.jpa.entity.GrOrderbudgetdtlSize;



@RestController
@RequestMapping(value = {"/gr/gr1234"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1234Controller extends BaseController{

    @Autowired
    GR1234Service service;

        @RequestMapping("/gr-orderbudgetval-single")
    public AppResponse grOrderbudgetvalSingle(@RequestBody GrOrderbudgetval data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetvalSingle(data));
    }

        @RequestMapping("/gr-orderbudget-single")
    public AppResponse grOrderbudgetSingle(@RequestBody GrOrderbudget data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetSingle(data));
    }

        @RequestMapping("/gr-orderbudgetdtl-size-single")
    public AppResponse grOrderbudgetdtlSizeSingle(@RequestBody GrOrderbudgetdtlSize data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetdtlSizeSingle(data));
    }

        @RequestMapping("/gr-orderbudgetdtl-po-list")
    public AppResponse grOrderbudgetdtlPoList(@RequestBody List<GrOrderbudgetdtlPo> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetdtlPoList(data));
    }

        @RequestMapping("/gr-orderbudgetdtl-size-list")
    public AppResponse grOrderbudgetdtlSizeList(@RequestBody List<GrOrderbudgetdtlSize> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetdtlSizeList(data));
    }

    //#API_SECTION#





} 
