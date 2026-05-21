/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetDtl;


/**
 *
 * @author pridesys
 */
public interface AC1050Dao extends BaseDao {

    Budget saveBudget(Budget reference);

    BudgetDtl saveBudgetDtl(BudgetDtl budgetDtl);

}
