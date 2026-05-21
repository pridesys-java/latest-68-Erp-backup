/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1055Dao extends BaseDao {

    void updateBudget(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Double amt,
            Long empNo, Long budgetTransNo, Long userNo, Long companyNo);

    void updateBudgetTransfer(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Double amt,
            Long empNo, Long budgetTransNo, Long flag, Long companyNo);
}
