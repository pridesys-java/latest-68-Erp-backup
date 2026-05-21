/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1055Dao;
import com.pridesyserp.ac.model.BudgetTransfer;

import com.pridesyserp.ac.service.AC1055Service;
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
@RestController(value = "AC1055Controller")
@RequestMapping(value = {"/ac/ac1055"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1055Controller extends BaseController {


    public static final String BUDGET_UPDATE = "/update-budget";
    public static final String BUDGET_TRANSFER_UPDATE = "/update-budget-transfer";

    private AC1055Dao dao;
    private AC1055Service service;
    private AuthService authService;

    @Autowired
    public AC1055Controller(AC1055Dao _dao, AC1055Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(BUDGET_UPDATE)
    public AppResponse updateBudget(
            @RequestParam(value = KEY.PERIOD_NO) Long periodNo,
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.BU_NO) Long buNo,
            @RequestParam(value = KEY.TRANSFER_BU) Long tranBu,
            @RequestParam(value = KEY.ACC_NO) Long accNo,
            @RequestParam(value = KEY.P_AMT) Double amt,
            @RequestParam(value = KEY.BUDGET_TRANSFER_NO) Long bdTransNo) {
        dao.updateBudget(periodNo, budgetNo, buNo, tranBu, accNo, amt, authService.getEmpNo(), bdTransNo, authService.getUserNo(), authService.getCompanyNo());
        return AppResponse.build(HttpStatus.OK);
    }

    //1054
    @RequestMapping(BUDGET_TRANSFER_UPDATE)
    public AppResponse updateBudgetTransfer(
            @RequestParam(value = KEY.PERIOD_NO) Long periodNo,
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.BU_NO) Long buNo,
            @RequestParam(value = KEY.TRANSFER_BU) Long tranBu,
            @RequestParam(value = KEY.ACC_NO) Long accNo,
            @RequestParam(value = KEY.P_AMT) Double amt,
            @RequestParam(value = KEY.P_FLAG) Long flag,
            @RequestParam(value = KEY.BUDGET_TRANSFER_NO) Long bdTransNo) {
        dao.updateBudgetTransfer(periodNo, budgetNo, buNo, tranBu, accNo, amt, authService.getEmpNo(), bdTransNo, flag, authService.getCompanyNo());
        return AppResponse.build(HttpStatus.OK);

    }

}
