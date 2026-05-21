/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.IN1034Dto;
import com.pridesyserp.in.service.IN1034Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 IN_1034 Item Track
 */
@RestController(value = "In1034Controller")
@RequestMapping(value = {"/in/in1034"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1034Controller extends BaseController {

    @Autowired
    IN1034Service service;

    @RequestMapping("/proc-item-track")
    public AppResponse procItemTrack(
            //  @RequestHeader(value = KEY.TOKEN) String token,
            @RequestBody IN1034Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.procItemTrack(data));
    }

    @RequestMapping("/proc-bank-data-delete")
    public AppResponse procBankDataDelete() {
        return AppResponse.build(HttpStatus.OK).body(service.procBankDataDelete());
    }

    @RequestMapping("/proc-stock-adjustment")
    public AppResponse procBstockAdjustment() {
        return AppResponse.build(HttpStatus.OK).body(service.procBstockAdjustment());
    }
    
    @RequestMapping("/proc-batch")
    public AppResponse procBatch(
          //  @RequestHeader(value = KEY.TOKEN) String token,
            @RequestBody IN1034Dto data) {
        return AppResponse.build(HttpStatus.OK).body(service.procBatch(data));
    }

}
