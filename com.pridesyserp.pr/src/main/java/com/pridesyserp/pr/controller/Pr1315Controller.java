package com.pridesyserp.pr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.pr.service.PR1315Service;

import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 


@RestController
@RequestMapping(value = {"/pr/pr1315"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pr1315Controller extends BaseController{

    @Autowired
    PR1315Service service;

    @RequestMapping("/save-subcontract-issue")
    public AppResponse prSubcontractIssue(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.prSubcontractIssue(data));
    }

} 
