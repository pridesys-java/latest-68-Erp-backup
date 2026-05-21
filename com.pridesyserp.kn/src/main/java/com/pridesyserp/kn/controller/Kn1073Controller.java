package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1073Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrOrderbudgetcost;
import com.pridesyserp.kn.jpa.entity.GrOrderbudgetcostdtl;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/kn/kn1073"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1073Controller extends BaseController{

    @Autowired
    KN1073Service service;

        @RequestMapping("/gr-orderbudget-cost-list")
    public AppResponse grOrderbudgetCostList(@RequestBody List<GrOrderbudgetcost> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetCostList(data));
    }

        @RequestMapping("/gr-orderbudgetcostdtl-list")
    public AppResponse grOrderbudgetcostdtlList(@RequestBody List<GrOrderbudgetcostdtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOrderbudgetcostdtlList(data));
    }

    //#API_SECTION#


} 
