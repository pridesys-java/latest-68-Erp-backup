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
import com.pridesyserp.ac.dao.AC1047Dao;

import com.pridesyserp.ac.service.AC1047Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
//import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1047Controller")
@RequestMapping(value = {"/ac/ac1047"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1047Controller extends BaseController {

    public static final String BUDGET_PENDINGS = "/get-budget-pendings";
    public static final String BUDGET_UPDATE = "/update-budget";
    private AC1047Dao dao;
    private AC1047Service service;
    private AuthService authService;

    @Autowired
    public AC1047Controller(AC1047Dao dao, AC1047Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(BUDGET_UPDATE)
    public AppResponse updateBudget(
            @RequestParam(value = KEY.PERIOD_NO) Long periodNo,
            @RequestParam(value = KEY.BUDGET_PERIOD_NO) Long budgetPeriodNo,
            @RequestParam(value = KEY.BU_NO) Long buNo,
            @RequestParam(value = KEY.TRANSFER_BU) Long transferBu,
            @RequestParam(value = KEY.ACC_NO) Long accNo,
            @RequestParam(value = KEY.P_AMT) Double pAmt) {
        dao.updateBudget(periodNo, budgetPeriodNo, buNo, transferBu, accNo, pAmt, authService.getEmpNo(), authService.getUserNo());
        return AppResponse.build(HttpStatus.OK);
    }

}
