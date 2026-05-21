package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1213Service; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPensionEmp;
import com.pridesyserp.hr.jpa.entity.HrPensionRelative;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1213"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1213Controller extends BaseController{

    @Autowired
    HR1213Service service;

        @RequestMapping("/save-hrpensionemp")
    public AppResponse hrPensionEmp(@RequestBody HrPensionEmp data){
        return AppResponse.build(HttpStatus.OK).body(service.savehrPensionEmp(data));
    }

        @RequestMapping("/save-hrpensionrelative")
    public AppResponse hrPensionRelative(@RequestBody List<HrPensionRelative> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionRelative(data));
    }

    //#API_SECTION#


} 
