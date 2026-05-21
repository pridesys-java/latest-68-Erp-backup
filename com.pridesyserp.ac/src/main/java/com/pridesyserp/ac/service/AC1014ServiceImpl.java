/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1014Dao;

import com.pridesyserp.ac.model.BankReconciliation;


import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
public class AC1014ServiceImpl implements AC1014Service {

    private AuthService authService;
    private AC1014Dao dao;

    @Autowired
    public AC1014ServiceImpl(AuthService _authService, AC1014Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

     

//    @Override
//    @Transactional
//    public List<QJournalDtls> saveQJournalDtls(List<QJournalDtls> qJournaDtl) {
//        List<QJournalDtls> resultQJournalSetup = new ArrayList<>();
//
//        for (QJournalDtls qJournalSetupList : qJournaDtl) {
//            qJournalSetupList.SS_CREATOR = authService.getUserNo();
//            qJournalSetupList.SS_OG_NO = authService.getCompanyNo();
//            qJournalSetupList.COMPANY_NO = authService.getCompanyNo();
//            qJournalSetupList.SS_MODIFIER = authService.getUserNo();
//            qJournalSetupList.QJ_NO = QJournalSetup.QJ_NUMBER;
//
//            QJournalDtls journalSetup = dao.saveQJournalDtls(qJournalSetupList);
//
//            if (qJournalSetupList.SQL_STATE != KEY.SQL_DELETE) {
//                // resultconvEmployees.add(dao.saveConvEmp(conemp));
//                resultQJournalSetup.add(journalSetup);
//            }
//        }
//
//        return resultQJournalSetup;
//    }
//
//    @Override
//    public Map getJournalInfo(String qJNo) {
//        Map<String, Object> journal = dao.getQuickJournal(qJNo);
//        journal.put("qJournalDtls", dao.getDetails(qJNo));
//        return journal;
//    }

//    @Override
//    public BankReconciliation updateBank(BankReconciliation bank) {
//        bank.SS_CREATOR = authService.getEmpNo();
//        bank.SS_OG_NO = authService.getCompanyNo();
//        bank.COMPANY_NO = authService.getCompanyNo(); 
//        if(bank != null){
//            bank = dao.updateBank(bank);
//        }
//        return bank;
//    }
    @Override
    @Transactional
    public List<BankReconciliation> updateBank(List<BankReconciliation> bank) {

        List<BankReconciliation> resultBankReconciliation = new ArrayList<>();
        for (BankReconciliation vType : bank) {
            vType.SS_CREATOR = authService.getUserNo();
            vType.SS_OG_NO = authService.getCompanyNo();
            vType.COMPANY_NO = authService.getCompanyNo();
            vType.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            BankReconciliation vtypes = dao.updateBank(vType);

            if (vtypes.SQL_STATE != KEY.SQL_DELETE) {
                resultBankReconciliation.add(vtypes);
            }

        }
        return resultBankReconciliation;
    }
}
