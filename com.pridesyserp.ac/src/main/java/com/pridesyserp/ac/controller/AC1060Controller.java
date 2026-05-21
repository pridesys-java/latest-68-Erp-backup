/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1060Dao;
import com.pridesyserp.ac.model.BankLoan;
import com.pridesyserp.ac.service.AC1060Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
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
@RestController(value = "AC1060Controller")
@RequestMapping(value = {"/ac/ac1060"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1060Controller extends BaseController {

    public static final String BANK_LOANS_ADD = "/save-bank-loans";
      public static final String BANK_LOANS_ADD_DTLS= "/save-bank-loan-dtls";

    private AC1060Dao dao;
    private AC1060Service service;
    private AuthService authService;

    @Autowired
    public AC1060Controller(AC1060Dao _dao, AC1060Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(BANK_LOANS_ADD)
    public AppResponse saveBankLoans(@RequestBody BankLoan bankLoan) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBankLoanList(bankLoan));
    }
    
//     @RequestMapping(BANK_LOANS_ADD_DTLS)
//    public AppResponse saveBankLoansDtls(@RequestBody BankLoan bankLoan) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveBankLoanDtls(bankLoan));
//    }

}
