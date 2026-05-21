/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1023Dao;
import com.pridesyserp.ac.model.BillChkDtl;

import com.pridesyserp.ac.model.CheckRegister;

import com.pridesyserp.ac.model.ChequeAuth;
import com.pridesyserp.ac.model.CheckStat;
import com.pridesyserp.ac.model.ChequePrint;
import com.pridesyserp.ac.model.MoneyCheckPay;
import com.pridesyserp.ac.model.ServiceCheckPay;

import com.pridesyserp.core.constant.KEY;

import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1023ServiceImpl implements AC1023Service {

    private AuthService authService;
    private AC1023Dao dao;

    @Autowired
    public AC1023ServiceImpl(AuthService _authService, AC1023Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Override
    @Transactional
    public List<CheckRegister> saveCheckRegisters(List<CheckRegister> checkRegisters) {
        List<CheckRegister> resultCheckRegister = new ArrayList<>();
        for (CheckRegister chekRegs : checkRegisters) {
            chekRegs.SS_CREATOR = authService.getUserNo();
            chekRegs.SS_OG_NO = authService.getCompanyNo();
            chekRegs.COMPANY_NO = authService.getCompanyNo();
            chekRegs.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            CheckRegister regChek = dao.saveCheckRegisters(chekRegs);

            if (regChek.SQL_STATE != KEY.SQL_DELETE) {
                resultCheckRegister.add(regChek);
            }


        }
        return resultCheckRegister;
    }

    @Override
    @Transactional
    public List<ChequeAuth> saveChequeAuths(List<ChequeAuth> chequeAuths) {
          List<ChequeAuth> resultChequeAuth = new ArrayList<>();
        for (ChequeAuth chkAuth : chequeAuths) {
            chkAuth.SS_CREATOR = authService.getUserNo();
            chkAuth.SS_OG_NO = authService.getCompanyNo();
            chkAuth.COMPANY_NO = authService.getCompanyNo();
            chkAuth.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            ChequeAuth chekAuth = dao.saveChequeAuths(chkAuth);

            if (chekAuth.SQL_STATE != KEY.SQL_DELETE) {
                  resultChequeAuth.add(chekAuth);
            }


        }
        return resultChequeAuth;
    }
    
    
       @Override    
       @Transactional
    public List<CheckStat> saveCheckStats(List<CheckStat> checkStats) {
        List<CheckStat> resultCheckStat = new ArrayList<>();
        for (CheckStat chkStats : checkStats) {
            chkStats.SS_CREATOR = authService.getUserNo();
            chkStats.SS_OG_NO = authService.getCompanyNo();
            chkStats.COMPANY_NO = authService.getCompanyNo();
            chkStats.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            CheckStat statCheck = dao.saveCheckStats(chkStats);

            if (statCheck.SQL_STATE != KEY.SQL_DELETE) {
                resultCheckStat.add(statCheck);
            }

        }
        return resultCheckStat;
    }
    
       @Override
    @Transactional
    public ChequePrint saveChequePrint(ChequePrint data) {
        data.SS_CREATOR = authService.getUserNo();
        data.SS_OG_NO = authService.getCompanyNo();
        data.SS_MODIFIER = authService.getUserNo();
        data.COMPANY_NO = authService.getCompanyNo();
       // chart.SS_CREATED_ON = DateUtils(Sysdate);
        //chart = dao.saveChart(chart);

        if (data.SQL_STATE != KEY.SQL_DELETE) {

            data = dao.saveChequePrint(data);
        }

        

        return data;
    }
    
     @Override
    @Transactional
    public List<BillChkDtl> saveBillChkDtl(List<BillChkDtl> dtlList) {
        List<BillChkDtl> resultBillChkDtl = new ArrayList<>();
        for (BillChkDtl data : dtlList) {
            data.SS_CREATOR = authService.getUserNo();
            data.SS_OG_NO = authService.getCompanyNo();
            data.COMPANY_NO = authService.getCompanyNo();
            data.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            BillChkDtl billChk = dao.saveBillChkDtl(data);

            if (billChk.SQL_STATE != KEY.SQL_DELETE) {

                resultBillChkDtl.add(billChk);
            }

        }
        return resultBillChkDtl;
    }
    
    @Override
    @Transactional
    public List<MoneyCheckPay> saveMoneyCheckPay(List<MoneyCheckPay> dtlList) {
        List<MoneyCheckPay> resultList = new ArrayList<>();
        for (MoneyCheckPay data : dtlList) {
            data.SS_CREATOR = authService.getUserNo();
            data.SS_OG_NO = authService.getCompanyNo();
            data.COMPANY_NO = authService.getCompanyNo();
            data.SS_MODIFIER = authService.getUserNo();
            MoneyCheckPay dataSave = dao.saveMoneyCheckPay(data);

            if (dataSave.SQL_STATE != KEY.SQL_DELETE) {

                resultList.add(dataSave);
            }

        }
        return resultList;
    }
    
    @Override
    @Transactional
    public List<ServiceCheckPay> saveServiceCheckPay(List<ServiceCheckPay> dtlList) {
        List<ServiceCheckPay> resultList = new ArrayList<>();
        for (ServiceCheckPay data : dtlList) {
            data.SS_CREATOR = authService.getUserNo();
            data.SS_OG_NO = authService.getCompanyNo();
            data.COMPANY_NO = authService.getCompanyNo();
            data.SS_MODIFIER = authService.getUserNo();
            ServiceCheckPay dataSave = dao.saveServiceCheckPay(data);

            if (dataSave.SQL_STATE != KEY.SQL_DELETE) {

                resultList.add(dataSave);
            }

        }
        return resultList;
    }
    

}
