/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlReturn;
import com.pridesyserp.sl.service.SL1022Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Sl1022Controller")
@RequestMapping(value = {"/sl/sl1022"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1022Controller extends BaseController {

    @Autowired
    SL1022Service service;

   @RequestMapping("/save-post-voucher")
    public AppResponse saveBillCollection(@RequestBody SlReturn data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

   
}

