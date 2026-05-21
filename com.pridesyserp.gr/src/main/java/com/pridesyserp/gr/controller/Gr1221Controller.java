package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrQtnfab;
import com.pridesyserp.gr.service.GR1221Service;
import java.util.List;

@RestController
@RequestMapping(value = {"/gr/gr1221"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1221Controller extends BaseController{

    @Autowired
    GR1221Service service;

    @RequestMapping("/gr-qtnfab-list")
    public AppResponse grQtnfabList(@RequestBody List<GrQtnfab> data){
        return AppResponse.build(HttpStatus.OK).body(service.grQtnfabList(data));
    }

    //#API_SECTION#


} 
