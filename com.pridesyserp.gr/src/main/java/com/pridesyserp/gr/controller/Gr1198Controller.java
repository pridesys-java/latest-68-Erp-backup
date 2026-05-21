package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1198Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrCommercialCostSlab;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/gr/gr1198"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1198Controller extends BaseController{

    @Autowired
    GR1198Service service;

        @RequestMapping("/gr-commercial-cost-slab-list")
    public AppResponse grCommercialCostSlabList(@RequestBody List<GrCommercialCostSlab> data){
        return AppResponse.build(HttpStatus.OK).body(service.grCommercialCostSlabList(data));
    }

    //#API_SECTION#

} 
