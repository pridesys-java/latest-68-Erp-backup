/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1051Dao;
import com.pridesyserp.ac.model.QJournalDtls;
import com.pridesyserp.ac.model.QJournalSetup;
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
public class AC1051ServiceImpl implements AC1051Service {

    private AuthService authService;
    private AC1051Dao dao;

    @Autowired
    public AC1051ServiceImpl(AuthService _authService, AC1051Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Override
    @Transactional
    public QJournalSetup saveQJournalSetup(QJournalSetup setup) {
        setup.SS_CREATOR = authService.getUserNo();
        setup.SS_OG_NO = authService.getCompanyNo();
        setup.COMPANY_NO = authService.getCompanyNo();
        setup.SS_MODIFIER = authService.getUserNo();

        if (setup.SQL_STATE != KEY.SQL_DELETE) {
            setup = dao.saveQJournalSetup(setup);
        }

        if (setup.qJournalDtls != null) {
            //   this.saveBankDtls(bank.bankDtls);
            setup.qJournalDtls = this.saveQJournalDtls(setup);
        }
        return setup;
    }

    @Override
  //  @Transactional
    public List<QJournalDtls> saveQJournalDtls(QJournalSetup setup) {
    	
    	List<QJournalDtls> qJournaDtl = setup.qJournalDtls;
    	
    	
        List<QJournalDtls> resultQJournalSetup = new ArrayList<>();

        for (QJournalDtls qJournalSetupList : qJournaDtl) {
        	dao.checkInvoiceDuplicate(setup, qJournalSetupList);
        	
            qJournalSetupList.SS_CREATOR = authService.getUserNo();
            qJournalSetupList.SS_OG_NO = authService.getCompanyNo();
            qJournalSetupList.COMPANY_NO = authService.getCompanyNo();
            qJournalSetupList.SS_MODIFIER = authService.getUserNo();
            qJournalSetupList.QJ_NO = QJournalSetup.QJ_NUMBER;

            QJournalDtls journalSetup = dao.saveQJournalDtls(qJournalSetupList);

            if (qJournalSetupList.SQL_STATE != KEY.SQL_DELETE) {
                // resultconvEmployees.add(dao.saveConvEmp(conemp));
                resultQJournalSetup.add(journalSetup);
            }
        }

        return resultQJournalSetup;
    }

   

}
