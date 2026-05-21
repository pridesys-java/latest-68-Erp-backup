package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1248Service;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPrlOrder;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/hr/hr1248"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1248Controller extends BaseController{

    @Autowired
    HR1248Service service;

    @RequestMapping("/save-prl-order")
    public AppResponse savePrlOrder(@RequestBody HrPrlOrder data){
        return AppResponse.build(HttpStatus.OK).body(service.savePrlOrder(data));
    }
    //#API_SECTION#

} 
