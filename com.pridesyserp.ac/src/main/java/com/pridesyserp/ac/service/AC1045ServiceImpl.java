/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1045Dao;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.ac.model.BudgetDtl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1045ServiceImpl implements AC1045Service {

    private AuthService authService;
    private AC1045Dao dao;

    @Autowired
    public AC1045ServiceImpl(AuthService _authService, AC1045Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }
    
    @Override
    @Transactional
    public List<Budget> saveBudgets(List<Budget> budgetList) {
        for (Budget budget : budgetList) {
            budget.SS_CREATOR = authService.getUserNo();
            budget.SS_OG_NO = authService.getCompanyNo();
            budget.COMPANY_NO = authService.getCompanyNo();
            budget.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

           // dao.saveBudgets(budget);
            Budget budgets = budget;//dao.saveBudgets(budget);

            if (budgets.SQL_STATE != KEY.SQL_DELETE) {
                dao.saveBudgets(budgets);
               // budgetList.add(budgets);
            }

            if (budgets.budgetDtlList != null && budgets.SaveDtl!=0) {
                budgets.budgetDtlList = this.saveBudgetsDtl(budget.budgetDtlList);
            }

        }
        return budgetList;
    }

    @Override
 //   @Transactional
    public List<BudgetDtl> saveBudgetsDtl(List<BudgetDtl> budgetDtlList) {
        List<BudgetDtl> resulBudgetDtlList = new ArrayList<>();
        for (BudgetDtl budgDtl : budgetDtlList) {
            budgDtl.SS_CREATOR = authService.getUserNo();
            budgDtl.SS_OG_NO = authService.getCompanyNo();
            budgDtl.COMPANY_NO = authService.getCompanyNo();
            budgDtl.SS_MODIFIER = authService.getUserNo();
            budgDtl.BUDGET_NO = Budget.BUDGET_PERIOD;

            BudgetDtl bdgDtl = dao.saveBudgetsDtl(budgDtl);
            if (bdgDtl.SQL_STATE != KEY.SQL_DELETE) {
                resulBudgetDtlList.add(bdgDtl);
            }
            //dao.saveVoucherList(voucherList);
        }
        return resulBudgetDtlList;
    }

//    @Transactional
//    public List<BudgetApproval> saveBudgetsApproval(List<BudgetApproval> budgetAppList,Long budgetNo) {
//        for (BudgetApproval budgetApp : budgetAppList) {
//            budgetApp.EMP_NO = authService.getEmpNo();
//            //  budgetApp.BUDGET_NO=Budget.BUDGET_PERIOD;
//
//            //   dao.saveBudgetApproval(budgetApp,budgetNo);
//            //  Budget budgets = dao.saveBudgets(budget);
//            BudgetApproval budgetsApp = dao.saveBudgetApproval(budgetApp,budgetNo);
//
//            if (budgetsApp.SQL_STATE != KEY.SQL_DELETE) {
//                dao.saveBudgetApproval(budgetsApp,budgetNo);
//            }
//
//        }
//        return budgetAppList;
//    }
    
  
    @Override
    @Transactional
    public void saveBudgetsApproval(Long budgetNo, Long empNo, Long status) {

        dao.saveBudgetApproval(budgetNo, empNo, status);

    }
   
    @Override
    @Transactional
    public List<BudgetApproval> saveBudgetApprovals(List<BudgetApproval> budgetApprovals) {
        for (BudgetApproval bdAppvs : budgetApprovals) {
            bdAppvs.SS_CREATOR = authService.getUserNo();
            bdAppvs.SS_OG_NO = authService.getCompanyNo();
            bdAppvs.COMPANY_NO = authService.getCompanyNo();
            bdAppvs.SS_MODIFIER = authService.getUserNo();
            dao.savebudgetApprovals(bdAppvs);

        }
        return budgetApprovals;
    }
}
