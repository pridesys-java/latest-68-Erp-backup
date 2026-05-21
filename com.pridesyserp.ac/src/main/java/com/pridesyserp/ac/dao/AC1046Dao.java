/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetDtl;

import org.springframework.stereotype.Repository;

@Repository
public interface AC1046Dao extends BaseDao {

    Budget saveBudget(Budget budget);

    BudgetDtl saveBudgetDtl(BudgetDtl budgetDtl);
    
     void updateBudgetStatus(Long budgetNo, Long empNo, Long status, Long approvalStatus);

}
