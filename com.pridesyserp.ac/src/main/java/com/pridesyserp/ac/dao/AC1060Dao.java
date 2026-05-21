/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.BankLoan;
import com.pridesyserp.ac.model.BankLoanDtl;

import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1060Dao extends BaseDao {

    BankLoan saveBankLoan(BankLoan bankLoan);

    BankLoanDtl saveBankLoanDtl(BankLoanDtl bankLoanType);
   

    void bankLoanDtlDelete(String bankLoanNo);
}
