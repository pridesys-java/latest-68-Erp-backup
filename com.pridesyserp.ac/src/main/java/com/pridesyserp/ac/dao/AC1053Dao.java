/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.BudgetTransfer;

import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1053Dao extends BaseDao {

    BudgetTransfer saveBudgetTransfer(BudgetTransfer budgetTransfer);

    Map createBudgetNotice(Long budgetTransferNo, Long fromBuNo, Long toBuNo, Long fromAccno, Double trnAmt, Long empNo, Long companyNo, String empName);
}
