/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1049Dao extends BaseDao {

    
    Budget saveBudgets(Budget budget);

     void removeBudgetApproval(Long budgetNo);

     BudgetApproval saveBudgetApproval(BudgetApproval bdApproval, String budgetNo);
}
