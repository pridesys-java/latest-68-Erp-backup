/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

//import com.pridesyserp.ac.dao.BaseDao;
import com.pridesyserp.ac.model.Bank;
import com.pridesyserp.ac.model.BankDtl;

import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys saveAcBank
 */
@Repository
public interface AC1003Dao extends BaseDao {

    Bank saveBank(Bank bank);

    BankDtl saveBankDtls(BankDtl bType);

    String bankDelete(String bankno);

}
