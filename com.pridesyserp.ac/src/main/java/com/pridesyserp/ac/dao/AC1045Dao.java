/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.ac.model.BudgetDtl;

import org.springframework.stereotype.Repository;

/**
 *
 * @author
 */
@Repository
public interface AC1045Dao extends BaseDao {

    Budget saveBudgets(Budget budget);

    void removeBudgetApproval(Long budgetNo, Long status);

    void saveBudgetApproval(Long budgetNo, Long empNo, Long status);

    BudgetDtl saveBudgetsDtl(BudgetDtl budgetDtl);

    void updateBudgetStatus(Long budgetNo, Long status);

    BudgetApproval savebudgetApprovals(BudgetApproval budApproval);
    
    String budgetDelete(String budgetNo);
}
