package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.jpa.entity.HrPromtransFile;
import com.pridesyserp.hr.service.HR1222Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreq;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1222"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1222Controller extends BaseController{

    @Autowired
    HR1222Service service;

    @RequestMapping("/save-promotion-req")
    public AppResponse savePromotionReq(@RequestBody HrPromtransreq data){
        return AppResponse.build(HttpStatus.OK).body(service.savePromotionReq(data));
    }

    @RequestMapping("/save-file-note")
    public AppResponse saveFileNote(@RequestBody HrPromtransFile data){
        return AppResponse.build(HttpStatus.OK).body(service.saveFileNote(data));
    }
    //#API_SECTION#

} 
