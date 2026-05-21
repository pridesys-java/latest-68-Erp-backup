/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import static com.pridesyserp.ac.controller.AC1045Controller.BUDGET_APPROVAL_UPDATE;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.dao.AC1046Dao;

import com.pridesyserp.ac.service.AC1046Service;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1046Controller")
@RequestMapping(value = {"/ac/ac1046"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1046Controller extends BaseController {

    public static final String BUDGET_ADD = "/save-budget";
     public static final String BUDGET_APPROVAL_UPDATE = "/save-budget-approval";

    private AC1046Dao dao;
    private AC1046Service service;
    private AuthService authService;

    @Autowired
    public AC1046Controller(AC1046Dao dao, AC1046Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(BUDGET_ADD)
    public AppResponse saveBudget(@RequestBody Budget budget) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBudget(budget));
    }
    
 
    @RequestMapping(BUDGET_APPROVAL_UPDATE)
    public AppResponse updateBudgetStatus(
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.EMP_NO) Long empNo,
            @RequestParam(value = KEY.STATUS) Long status,
            @RequestParam(value = KEY.APPROVAL_STATUS) Long approvalStatus
    ) {
        dao.updateBudgetStatus(budgetNo, empNo, status, approvalStatus);
        return AppResponse.build(HttpStatus.OK);
    }

}
