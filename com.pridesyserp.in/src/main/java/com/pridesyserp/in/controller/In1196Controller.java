/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InBillPayment;
import com.pridesyserp.in.service.IN1196Service;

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
 * IN_1196 LC Payment
 */
@RestController(value = "In1196Controller")
@RequestMapping(value = {"/in/in1196"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1196Controller extends BaseController {

    @Autowired
    IN1196Service service;

    @RequestMapping("/save-bill-payment")
    public AppResponse saveBillPayment(@RequestBody Map<String, Object> data) {
        return service.saveBillPayment(data);
    }

    @RequestMapping("/remove-bill-payment")
    public AppResponse delete(
            @RequestParam("BILL_PAYNO") Long billPayNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(billPayNo));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody InBillPayment data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

}
