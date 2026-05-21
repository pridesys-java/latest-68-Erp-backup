/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1052Dao extends BaseDao {
  
    Map updateBudgetHead(Long  periodno, Long budgetNo, Long buNo,
            Long trnBu, Long accNo, Long trnAccno, Double amt, Long empNo,Long ompanyNo);
}
