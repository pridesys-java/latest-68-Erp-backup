package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1197Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrCmCosting;



@RestController
@RequestMapping(value = {"/gr/gr1197"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1197Controller extends BaseController{

    @Autowired
    GR1197Service service;

        @RequestMapping("/gr-cm-costing-single")
    public AppResponse grCmCostingSingle(@RequestBody GrCmCosting data){
        return AppResponse.build(HttpStatus.OK).body(service.grCmCostingSingle(data));
    }

        @RequestMapping("/gr-cm-costing-list")
    public AppResponse grCmCostingList(@RequestBody List<GrCmCosting> data){
        return AppResponse.build(HttpStatus.OK).body(service.grCmCostingList(data));
    }

    //#API_SECTION#


} 
