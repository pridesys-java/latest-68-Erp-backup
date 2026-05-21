/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.entity.SlOrder;
import com.pridesyserp.sl.service.SL1055Service;

import java.util.Map;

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
@RestController(value = "Sl1055Controller")
@RequestMapping(value = {"/sl/sl1055"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1055Controller extends BaseController {

    @Autowired
    SL1055Service service;

    @RequestMapping("/save-order")
    public AppResponse saveslOrder(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveslOrder(data));
    }


    @RequestMapping("/remove-order")
    public AppResponse delete(@RequestParam("SO_NO") Long soNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(soNo));
    }
    
     @RequestMapping("/get-cust-history")
    public AppResponse getCutHistory(@RequestBody SlOrder data) {
        return AppResponse.build(HttpStatus.OK).body(service.getCutHistory(data));
    }
    
      @RequestMapping("/proc-get-price")
    public AppResponse procGetPrice(@RequestBody SlOrder data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetPrice(data));
    }


   
}
