package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1503Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrMachine;


@RestController
@RequestMapping(value = {"/gr/gr1503"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1503Controller extends BaseController{

    @Autowired
    GR1503Service service;

    @RequestMapping("/save-gr-opration")
    public AppResponse grOperation(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOperation(data));
    }
} 
