/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1053Dao;
import com.pridesyserp.ac.model.BudgetTransfer;
import com.pridesyserp.ac.service.AC1053Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.List;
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
 * @author LENOVO
 */
@RestController(value = "AC1053Controller")
@RequestMapping(value = {"/ac/ac1053"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1053Controller extends BaseController {

    public static final String BUDGET_TRANSFERS = "/get-budget-transfers";
    public static final String BUDGET_TRANSFER_ADD = "/save-budget-transfer";
    public static final String VIEWS = "/get-views";
    public static final String BUDGET_NOTICE_CREATE = "/create-budget-notice";
    public static final String BU_NAMES_BY_PERIOD_NO = "/get-bu-names-by-period-no";

    private AC1053Dao dao;
    private AC1053Service service;
    private AuthService authService;

    @Autowired
    public AC1053Controller(AC1053Dao _dao, AC1053Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    

    @RequestMapping(BUDGET_TRANSFER_ADD)
    public AppResponse saveVoucherTypes(@RequestBody List<BudgetTransfer> budgeTransfer) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBudgetTransfer(budgeTransfer));
    }

   

    @RequestMapping(BUDGET_NOTICE_CREATE)
    public AppResponse createChequeSetup(
            @RequestParam(value = KEY.BUDGET_TRANSFER_NO) Long bTransNo,
            @RequestParam(value = KEY.FROM_BU_NO) Long toBuNo,
            @RequestParam(value = KEY.TO_BU_NO) Long fromBuNo,
            @RequestParam(value = KEY.FROM_ACC_NO) Long fromAcc,
            @RequestParam(value = KEY.P_AMT) Double amt,
            @RequestParam(value = KEY.EMP_NAME) String empName) {
        return AppResponse.build(HttpStatus.OK).body(dao.createBudgetNotice(bTransNo, fromBuNo, toBuNo, fromAcc, amt, authService.getEmpNo(), authService.getCompanyNo(), empName));
    }

   
}
