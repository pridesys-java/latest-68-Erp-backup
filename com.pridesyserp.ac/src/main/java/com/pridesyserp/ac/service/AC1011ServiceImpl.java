/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1011Dao;

import com.pridesyserp.ac.model.StatementMstrSetup;
import com.pridesyserp.ac.model.StatementSetup;

import com.pridesyserp.core.constant.KEY;
import java.util.List;

import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
public class AC1011ServiceImpl implements AC1011Service {

    private AuthService authService;
    private AC1011Dao dao;

    @Autowired
    public AC1011ServiceImpl(AuthService _authService, AC1011Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

   
@Override
    @Transactional
    public StatementMstrSetup saveStatementmstr(StatementMstrSetup statementMstrSetup) {
        statementMstrSetup.SS_CREATOR = authService.getUserNo();
        statementMstrSetup.SS_OG_NO = authService.getCompanyNo();
        statementMstrSetup.SS_MODIFIER = authService.getCompanyNo();
        statementMstrSetup.COMPANY_NO = authService.getCompanyNo();
        
        
        if (statementMstrSetup.SQL_STATE != KEY.SQL_DELETE) {
            statementMstrSetup = dao.saveStatement(statementMstrSetup);
        }

        if (statementMstrSetup.DTL_LIST != null) {
            //  this.saveStatementSetupList(statementMstrSetup.statmentSetupList);
            statementMstrSetup.DTL_LIST = this.saveStatementSetupList(statementMstrSetup.DTL_LIST);
        }

        return statementMstrSetup;
    }

    @Override
   // @Transactional
    public List<StatementSetup> saveStatementSetupList(List<StatementSetup> StatementSetupList) {

        List<StatementSetup> resultStatementSetup = new ArrayList<>();
        for (StatementSetup SType : StatementSetupList) {
            SType.SS_CREATOR = authService.getUserNo();
            SType.SS_OG_NO = authService.getCompanyNo();
            SType.COMPANY_NO = authService.getCompanyNo();
            SType.SS_MODIFIER = authService.getCompanyNo();
            SType.MSTR_SETUP_NO = StatementMstrSetup.MSTR_NO;
            //dao.saveStatementSetupList(SType);
            //   resultStatementSetup.add(dao.saveStatementSetupList(SType));

            StatementSetup stypes = dao.saveStatementSetupList(SType);

            if (stypes.SQL_STATE != KEY.SQL_DELETE) {
                resultStatementSetup.add(stypes);
            }

        }
        return resultStatementSetup;
    }

}
