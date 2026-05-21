/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.ac.service.AC1130Service;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1130Controller")
@RequestMapping(value = {"/ac/ac1130"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1130Controller {

    @Autowired
    AC1130Service service;

    @RequestMapping("/save-money-requisition")
    public AppResponse saveMoneySchedule(@RequestBody Moneyreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMoneyReq(data));
    }
    
     @RequestMapping("/remove-money-requisition")
    public AppResponse delete(@RequestParam("MONEYREQ_NO") Long moneyReqNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMoneyReq(moneyReqNo));
    }

}
