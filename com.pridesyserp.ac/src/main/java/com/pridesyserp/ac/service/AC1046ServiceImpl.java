/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;


import com.pridesyserp.ac.dao.AC1046Dao;
import com.pridesyserp.ac.model.Budget;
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
 * @author pridesys
 */
@Service
public class AC1046ServiceImpl implements AC1046Service {

    private AuthService authService;
    private AC1046Dao dao;

    @Autowired
    public AC1046ServiceImpl(AuthService _authService, AC1046Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Transactional
    @Override
    public Budget saveBudget(Budget budget) {
        budget.SS_CREATOR = authService.getUserNo();
        budget.SS_OG_NO = authService.getCompanyNo();
        budget.SS_MODIFIER = authService.getUserNo();
        budget.COMPANY_NO = authService.getCompanyNo();
        //bank = dao.saveBank(bank);

        if (budget.SQL_STATE != KEY.SQL_DELETE) {
            budget = dao.saveBudget(budget);
        }

        if (budget.budgetDtlList != null) {
            //   this.saveBankDtls(bank.bankDtls);
            budget.budgetDtlList = this.saveBudgetDtl(budget.budgetDtlList);
        }
        return budget;
    }

   // @Transactional
      @Override
    public List<BudgetDtl> saveBudgetDtl(List<BudgetDtl> BudgetDtlList) {
        List<BudgetDtl> resultBudgetDtl = new ArrayList<>();
        for (BudgetDtl budgetDtl : BudgetDtlList) {
            budgetDtl.SS_CREATOR = authService.getUserNo();
            budgetDtl.SS_OG_NO = authService.getCompanyNo();
            budgetDtl.COMPANY_NO = authService.getCompanyNo();
            budgetDtl.SS_MODIFIER = authService.getUserNo();

            BudgetDtl budgetDt = dao.saveBudgetDtl(budgetDtl);
            if (budgetDt.SQL_STATE != KEY.SQL_DELETE) {
                resultBudgetDtl.add(budgetDt);
            }

        }
        return resultBudgetDtl;
    }

}
