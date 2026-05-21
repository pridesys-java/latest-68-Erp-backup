/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.BankReconciliation;
import java.sql.Date;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1014Dao extends BaseDao {

    BankReconciliation updateBank(BankReconciliation bank);

    Map bankReconciled(String recType, Long bankNo, Date stDate, Date endDate);

    Map procBalanceQuery(Date stDate, Date endDate, Long accNo);
}
