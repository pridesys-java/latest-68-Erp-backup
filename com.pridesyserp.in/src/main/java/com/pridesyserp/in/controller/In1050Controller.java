/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.jpa.entity.InBilldtl;
import com.pridesyserp.in.jpa.entity.InLoanBill;
import com.pridesyserp.in.service.IN1050Service;
import java.util.List;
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
 * IN_1050 Supplier Invoice
 */
@RestController(value = "In1050Controller")
@RequestMapping(value = {"/in/in1050"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1050Controller extends BaseController {

    @Autowired
    IN1050Service service;

    @RequestMapping("/save-bill")
    public AppResponse saveBill(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBill(data));
    }

    @RequestMapping("/remove-bill")
    public AppResponse delete(
            @RequestParam("BILL_NO") Long billNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(billNo));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));

    }

    @RequestMapping("/get-dtl-data")
    public AppResponse saveExperiance(@RequestBody List<InBilldtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.getData(dataList));
    }
    
    
    @RequestMapping("/save-loan-bill")
    public AppResponse saveLoanBill(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanBill(dataList));
    }


    
}
