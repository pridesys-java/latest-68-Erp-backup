/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.dao.AC1022Dao;

import com.pridesyserp.ac.model.CheckSetup;

import com.pridesyserp.ac.service.AC1022Service;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
//import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;

import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1022Controller")
@RequestMapping(value = {"/ac/ac1022"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1022Controller extends BaseController {

 
    public static final String CHEQUE_SET_UP = "/create-cheque-set-up";
    public static final String CHEQUE_REMOVE = "/remove-cheque";
    public static final String CHECK_SET_UP_ADD = "/save-check-set-up";
    private AC1022Dao dao;
    private AC1022Service service;
    private AuthService authService;

    @Autowired
    public AC1022Controller(AC1022Dao dao, AC1022Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

  

    @RequestMapping(CHEQUE_SET_UP)
    public AppResponse createChequeSetup(
            @RequestParam(value = KEY.CHECKBOOK_ID,required = false) String chequeBookId,
            @RequestParam(value = KEY.BANK_ACC_NO) String bankAccNo,
            @RequestParam(value = KEY.CHECK_COUNT) String checkCount,
            @RequestParam(value = KEY.FIRST_CHEQUE_NO) String firstChequeno,
            @RequestParam(value = KEY.VTYPE_NO) Long vTypeNo,
            @RequestParam("ALIAS") String alias,
            @RequestParam(value = KEY.STATUS) Long status) {
        return AppResponse.build(HttpStatus.OK).body(dao.createChequeSetup(chequeBookId, bankAccNo, checkCount, firstChequeno, vTypeNo, status, authService.getEmpNo(),alias, authService.getCompanyNo()));
    }

    @RequestMapping(CHEQUE_REMOVE)
    public AppResponse removeChequeSetup(
            @RequestParam(value = KEY.BANK_ACC_NO) String bankAccNo,
            @RequestParam(value = KEY.CHECKBOOK_ID) String chequeBookId
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.removeChequeSetup(bankAccNo, chequeBookId));
    }

    @RequestMapping(CHECK_SET_UP_ADD)
    public AppResponse saveCheckSetups(@RequestBody List<CheckSetup> checkSetups) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCheckSetups(checkSetups));
    }

}
