package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1123Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrBuyerstyle;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/gr/gr1123"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1123Controller extends BaseController{

    @Autowired
    GR1123Service service;

    @RequestMapping("/gr-buyerstyle")
    public AppResponse grBuyerstyle(@RequestBody GrBuyerstyle data){
        return AppResponse.build(HttpStatus.OK).body(service.grBuyerstyle(data));
    }
    
    @RequestMapping("/save-gr-buyerstyle-list")
    public AppResponse saveGrBuyerstyleList(@RequestBody List<Map<String, Object>> data){
        return AppResponse.build(HttpStatus.OK).body(service.saveGrBuyerstyleList(data));
    }
    

} 
