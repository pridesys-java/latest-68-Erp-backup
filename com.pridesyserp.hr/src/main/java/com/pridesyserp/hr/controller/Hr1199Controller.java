package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1199Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPrlTran;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/hr/hr1199"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1199Controller extends BaseController{

    @Autowired
    HR1199Service service;

        @RequestMapping("/hr-prl-tran")
    public AppResponse hrPrlTran(@RequestBody HrPrlTran data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPrlTran(data));
    }

    //#API_SECTION#

} 
