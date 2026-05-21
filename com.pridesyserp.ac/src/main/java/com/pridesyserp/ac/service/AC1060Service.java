/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.jpa.entity.AcBankLoanSanction;
import com.pridesyserp.ac.model.BankLoan;
import com.pridesyserp.ac.model.BankLoanDtl;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface AC1060Service {

    BankLoan saveBankLoanList(BankLoan bankLoan);

    AcBankLoanSanction saveBankLoanSanction(AcBankLoanSanction acBankLoanSanction);

    List<BankLoanDtl> saveBankDtls(List<BankLoanDtl> BankDtlList);

}
