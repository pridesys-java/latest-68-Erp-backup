/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Moneypay;
import com.pridesyserp.ac.service.AC1282Service;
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
@RestController(value = "AC1282Controller")
@RequestMapping(value = {"/ac/ac1282"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1282Controller {

    @Autowired
    AC1282Service service;

    @RequestMapping("/save-money-payment")
    public AppResponse saveMoneySchedule(@RequestBody Moneypay data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMoneypay(data));
    }
    
     @RequestMapping("/remove-money-payment")
    public AppResponse delete(@RequestParam("MONEYPAY_NO") Long moneyPayNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMoneyReq(moneyPayNo));
    }
    
    
    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody Moneypay data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

}
