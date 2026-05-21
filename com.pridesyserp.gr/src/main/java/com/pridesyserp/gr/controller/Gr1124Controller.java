package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1124Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.SlSalescontract;


@RestController
@RequestMapping(value = {"/gr/gr1124"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1124Controller extends BaseController{

    @Autowired
    GR1124Service service;

    @RequestMapping("/sl-salescontract")
    public AppResponse slSalescontract(@RequestBody SlSalescontract data){
        return AppResponse.build(HttpStatus.OK).body(service.slSalescontract(data));
    }
    
    @RequestMapping("/save-sales-contract-list")
    public AppResponse saveSalescontractList(@RequestBody List<Map<String, Object>> data){
        return AppResponse.build(HttpStatus.OK).body(service.saveSalescontractList(data));
    }

} 
