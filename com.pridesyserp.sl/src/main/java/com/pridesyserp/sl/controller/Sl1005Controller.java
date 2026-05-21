/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.service.SL1005Service;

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
@RestController(value = "Sl1005Controller")
@RequestMapping(value = {"/sl/sl1005"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1005Controller extends BaseController {

    @Autowired
    SL1005Service service;

    @RequestMapping("/save-invoice")
    public AppResponse saveInvoice(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoice(data));
    }


    @RequestMapping("/remove-invoice")
    public AppResponse delete(@RequestParam("SI_NO") Long SiNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(SiNo));
    }
    
     @RequestMapping("/save-post-voucher")
    public AppResponse savePost(@RequestBody SlInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePost(data));
    }
    
    
   

   
}
