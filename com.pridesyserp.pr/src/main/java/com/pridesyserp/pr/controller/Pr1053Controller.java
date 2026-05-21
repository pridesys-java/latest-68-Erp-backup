package com.pridesyserp.pr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.pr.service.PR1049Service;
import com.pridesyserp.pr.service.PR1053Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping(value = {"/pr/pr1053"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pr1053Controller extends BaseController{

    @Autowired
    PR1053Service service;

    @RequestMapping("/save-fab-cost")
    public AppResponse saveOperation(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.savePrFabCost(data));
    }

} 
