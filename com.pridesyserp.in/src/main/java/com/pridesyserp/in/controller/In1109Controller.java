/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InLoanorder;
import com.pridesyserp.in.jpa.entity.InLoanorderdtl;
import com.pridesyserp.in.service.IN1109Service;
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
 * IN_1109 Loan Order
 */
@RestController(value = "In1109Controller")
@RequestMapping(value = {"/in/in1109"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1109Controller extends BaseController {

    @Autowired
    IN1109Service service;

    @RequestMapping("/save-loan-order")
    public AppResponse saveLoanorder(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanorder(data));
    }

    @RequestMapping("/remove-loan-order")
    public AppResponse deleteLoanOrder(
            @RequestParam("LOAN_NO") Long loanNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteLoanOrder(loanNo));
    }

    @RequestMapping("/save-loan-req-dtl")
    public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanOrderDtl(dataList));
    }

    @RequestMapping("/proc-get-price")
    public AppResponse saveApprove(@RequestBody InLoanorder data) {
        return AppResponse.build(HttpStatus.OK).body(service.getPrice(data));
    }

    @RequestMapping("/proc-create-amentment")
    public AppResponse procCreateAmentment(@RequestParam("LOAN_NO") Long loanNo) {
        return AppResponse.build(HttpStatus.OK).body(service.procCreateAmentment(loanNo));
    }

}
