package com.pridesyserp.pr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.pr.service.PR1007Service;
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 


@RestController
@RequestMapping(value = {"/pr/pr1007"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pr1007Controller extends BaseController{

    @Autowired
    PR1007Service service;

    @RequestMapping("/save-operation")
    public AppResponse saveOperation(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.saveOperation(data));
    }

} 
