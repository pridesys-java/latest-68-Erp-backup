/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1052Dao;

import com.pridesyserp.ac.service.AC1052Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1052Controller")
@RequestMapping(value = {"/ac/ac1052"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1052Controller extends BaseController {

  
    public static final String BUDGET_HEAD_UPDATE = "/update-budget-head";

    private AC1052Dao dao;
    private AC1052Service service;
    private AuthService authService;

    @Autowired
    public AC1052Controller(AC1052Dao dao, AC1052Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }


    @RequestMapping(BUDGET_HEAD_UPDATE)
    public AppResponse updateBudgetHead(
            @RequestParam(value = KEY.BUDGET_PERIOD_NO) Long periodNo,
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.TRANSFER_BU) Long trnBu,
            @RequestParam(value = KEY.ACC_NO) Long accNo,
            @RequestParam(value = KEY.TRAN_ACC_NO) Long trnAccNo,
            @RequestParam(value = KEY.P_AMT) Double amt) {
        return AppResponse.build(HttpStatus.OK).body(dao.updateBudgetHead(periodNo, budgetNo, trnBu, accNo, accNo, trnAccNo, amt, authService.getEmpNo(), authService.getCompanyNo()));
    }
}
