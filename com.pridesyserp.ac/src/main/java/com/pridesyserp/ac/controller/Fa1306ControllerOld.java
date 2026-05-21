package com.pridesyserp.ac.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.ac.service.FA1306Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.ac.jpa.entity.AcInItem;
import com.pridesyserp.ac.jpa.entity.AcInItemBuAcc;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/ac/fa1306"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Fa1306ControllerOld extends BaseController{

    @Autowired
    FA1306Service service;

        @RequestMapping("/in-item-fa-single")
    public AppResponse inItemFaSingle(@RequestBody AcInItem data){
        return AppResponse.build(HttpStatus.OK).body(service.inItemFaSingle(data));
    }

        @RequestMapping("/fa-save-in-item-bu-acc")
    public AppResponse faSaveInItemBuAcc(@RequestBody List<AcInItemBuAcc> data){
        return AppResponse.build(HttpStatus.OK).body(service.faSaveInItemBuAcc(data));
    }

    //#API_SECTION#


} 
