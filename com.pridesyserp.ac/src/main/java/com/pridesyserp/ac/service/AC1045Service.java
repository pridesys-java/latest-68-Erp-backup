/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.ac.model.BudgetDtl;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface AC1045Service {

    List<Budget> saveBudgets(List<Budget> budgetList);

  //  public List<BudgetApproval> saveBudgetsApproval(List<BudgetApproval> budgetAppList,Long budgetNo);
     void saveBudgetsApproval(Long budgetNo, Long empNo, Long status);

     List<BudgetDtl> saveBudgetsDtl(List<BudgetDtl> budgetDtlList);
     
      List<BudgetApproval> saveBudgetApprovals(List<BudgetApproval> budgetApprovals);
}
