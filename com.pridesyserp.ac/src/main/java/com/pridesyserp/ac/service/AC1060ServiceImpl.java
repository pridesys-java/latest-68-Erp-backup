/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1060Dao;
import com.pridesyserp.ac.jpa.entity.AcBankLoanSanction;
import com.pridesyserp.ac.jpa.repo.AcBankLoanSanctionRepo;
import com.pridesyserp.ac.model.BankLoan;
import com.pridesyserp.ac.model.BankLoanDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1060ServiceImpl implements AC1060Service {

    private AuthService authService;
    private AC1060Dao dao;

    @Autowired
    ModelService modelService;

    @Autowired
    AcBankLoanSanctionRepo acBankLoanSanctionRepo;

    @Autowired
    public AC1060ServiceImpl(AuthService _authService, AC1060Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Transactional
    @Override
    public AcBankLoanSanction saveBankLoanSanction(AcBankLoanSanction data) {

        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(acBankLoanSanctionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(acBankLoanSanctionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            acBankLoanSanctionRepo.deleteById(data.pickNo());
        }

        return data;
    }

    @Transactional
    @Override
    public BankLoan saveBankLoanList(BankLoan bankLoan) {

        bankLoan.SS_CREATOR = authService.getUserNo();
        bankLoan.SS_OG_NO = authService.getCompanyNo();
        bankLoan.COMPANY_NO = authService.getCompanyNo();
        bankLoan.SS_MODIFIER = authService.getUserNo();
        // Long bankLoan1 =BankLoan.BANK_NUMBER();

        if (bankLoan.SQL_STATE != KEY.SQL_DELETE) {
            if (bankLoan.CHCK_LOAN_CAL == 1) {
                String bkLoanNo = bankLoan.BANKLOAN_NO;
                dao.bankLoanDtlDelete(bkLoanNo);
                bankLoan = dao.saveBankLoan(bankLoan);

            } else {
//             String bkLoanNo = bankLoan.BANKLOAN_NO;
//            dao.bankLoanDtlDelete(bkLoanNo);
                bankLoan = dao.saveBankLoan(bankLoan);
            }

        }

        if (bankLoan.bankLoanDtl != null) {
            //   this.saveBankDtls(bank.bankDtls);
            // String bkLoanNo = bankLoan.BANKLOAN_NO;
            // dao.bankLoanDtlDelete(bkLoanNo);
            bankLoan.bankLoanDtl = this.saveBankDtls(bankLoan.bankLoanDtl);
        }

        return bankLoan;
    }

    //@Transactional
    public List<BankLoanDtl> saveBankDtls(List<BankLoanDtl> BankDtlList) {
        List<BankLoanDtl> resultBankDtl = new ArrayList<>();
        for (BankLoanDtl BType : BankDtlList) {
            BType.SS_CREATOR = authService.getUserNo();
            BType.SS_OG_NO = authService.getCompanyNo();
            BType.COMPANY_NO = authService.getCompanyNo();
            BType.SS_MODIFIER = authService.getUserNo();
            BType.BANKLOAN_NO = BankLoan.BANK_NUMBER;

            BankLoanDtl bdtl = dao.saveBankLoanDtl(BType);
            if (bdtl.SQL_STATE != KEY.SQL_DELETE) {
                resultBankDtl.add(bdtl);
            }

        }
        return resultBankDtl;
    }

}
