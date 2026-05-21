/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1054Dao extends BaseDao {

    void updateBudget(Long periodNo, Long budgetNo, Long buNo, Long trnBu, Long accNo, Long amt,
            Long empNo, Long budgetTransNo, Long userNo, Long companyNo);
}
