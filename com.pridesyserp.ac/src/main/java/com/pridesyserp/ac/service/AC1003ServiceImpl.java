/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1003Dao;
import java.util.List;
import com.pridesyserp.ac.model.Bank;
import com.pridesyserp.ac.model.BankDtl;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.RepSetup;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * /**
 *
 * @author pridesys
 */
@Service
public class AC1003ServiceImpl implements AC1003Service {

    private AuthService authService;
    private AC1003Dao dao;

    @Autowired
    public AC1003ServiceImpl(AuthService _authService, AC1003Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

  
    @Override
    @Transactional
    public Bank saveBank(Bank bank) {
        bank.SS_CREATOR = authService.getUserNo();
        bank.SS_OG_NO = authService.getCompanyNo();
        bank.SS_MODIFIER = authService.getUserNo();
        bank.COMPANY_NO = authService.getCompanyNo();
        //bank = dao.saveBank(bank);

        if (bank.SQL_STATE != KEY.SQL_DELETE) {
            bank = dao.saveBank(bank);
        }

        if (bank.bankDtls != null) {
            //   this.saveBankDtls(bank.bankDtls);
            bank.bankDtls = this.saveBankDtls(bank.bankDtls);
        }

        return bank;
    }
    @Override
  //  @Transactional
    public List<BankDtl> saveBankDtls(List<BankDtl> BankDtlList) {
        List<BankDtl> resultBankDtl = new ArrayList<>();
        for (BankDtl BType : BankDtlList) {
            BType.SS_CREATOR = authService.getUserNo();
            BType.SS_OG_NO = authService.getCompanyNo();
            BType.COMPANY_NO = authService.getCompanyNo();
            BType.SS_MODIFIER = authService.getUserNo();
            BType.BANK_NO = Bank.BANK_NUMBER;
            //  dao.saveBankDtls(BType);
            //resultBankDtl.add(dao.saveBankDtls(BType));
            
             BankDtl bdtl = dao.saveBankDtls(BType);
            if (bdtl.SQL_STATE != KEY.SQL_DELETE) {
                resultBankDtl.add(bdtl);
            }

        }
        return resultBankDtl;
    }
    
    
     
    
    
}
