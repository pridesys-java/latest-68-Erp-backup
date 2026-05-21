/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import static com.pridesyserp.ac.controller.AC1009Controller.REMOVE_REPOSITORY;
import com.pridesyserp.ac.dao.AC1045Dao;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.ac.service.AC1045Service;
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
/**
 *
 */
@RestController(value = "AC1045Controller")
@RequestMapping(value = {"/ac/ac1045"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1045Controller extends BaseController {

    public static final String BUDGETS = "/get-budgets";
    public static final String BUDGET_DETAILS = "/get-budget-details";
    public static final String BUDGET_ADD = "/save-budget";
    public static final String STATUS = "/get-status";
    public static final String BUDGET_APPROVAL_REMOVE = "/remove-budget-approval";
    public static final String BUDGET_APPROVAL_UPDATE = "/update-budget-approval";
    public static final String BUDGET_APPROVAL_ADD = "/save-budget-approval";
    public static final String BUDGET_DETAILS_BY_BUDGET_NO = "/get-budget-details-by-budget-no";
    public static final String BUDGET_APPROVALS_ADD = "/save-budget-approvals";
    public static final String REMOVE_BUDGET = "/remove-budget";

    private final AC1045Dao dao;
    private AC1045Service service;
    private AuthService authService;

    @Autowired
    public AC1045Controller(AC1045Dao _dao, AC1045Service _service, AuthService authService) {
        this.dao = (AC1045Dao) _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(BUDGET_ADD)
    public AppResponse saveBudgets(@RequestBody List<Budget> budgetList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBudgets(budgetList));
    }

    @RequestMapping(BUDGET_APPROVAL_REMOVE)
    public AppResponse removeBudgetApproval(
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.STATUS) Long status) {
        dao.removeBudgetApproval(budgetNo, status);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(BUDGET_APPROVAL_UPDATE)
    public AppResponse updateBudgetStatus(
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.STATUS) Long status
    ) {
        dao.updateBudgetStatus(budgetNo, status);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(BUDGET_APPROVAL_ADD)
    public AppResponse saveBudgetApproval(
            @RequestParam(value = KEY.BUDGET_NO) Long budgetNo,
            @RequestParam(value = KEY.STATUS) Long status) {
        service.saveBudgetsApproval(budgetNo, authService.getEmpNo(), status);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(BUDGET_APPROVALS_ADD)
    public AppResponse saveBudgetApprovals(@RequestBody List<BudgetApproval> budgetApprovals) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBudgetApprovals(budgetApprovals));
    }
    
      
    @RequestMapping(REMOVE_BUDGET)
    public AppResponse removeBudget(
            @RequestParam(value = KEY.BUDGET_NO) String budgetNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.budgetDelete(budgetNo));
    }
}
