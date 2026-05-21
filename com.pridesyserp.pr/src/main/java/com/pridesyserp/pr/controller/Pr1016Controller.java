package com.pridesyserp.pr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.pr.service.PR1016Service;
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 


@RestController
@RequestMapping(value = {"/pr/pr1016"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pr1016Controller extends BaseController{

    @Autowired
    PR1016Service service;

    @RequestMapping("/save-pr-design")
    public AppResponse savePrDesign(@RequestBody Map<String, Object> data){
        return AppResponse.build(HttpStatus.OK).body(service.savePrDesign(data));
    }

} 
