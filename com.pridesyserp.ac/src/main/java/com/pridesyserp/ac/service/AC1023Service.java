/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.BillChkDtl;
import com.pridesyserp.ac.model.CheckRegister;
import com.pridesyserp.ac.model.CheckStat;
import com.pridesyserp.ac.model.ChequeAuth;
import com.pridesyserp.ac.model.ChequePrint;
import com.pridesyserp.ac.model.MoneyCheckPay;
import com.pridesyserp.ac.model.ServiceCheckPay;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface AC1023Service {

    List<CheckRegister> saveCheckRegisters(List<CheckRegister> checkRegisters);

    List<ChequeAuth> saveChequeAuths(List<ChequeAuth> chequeAuths);

    List<CheckStat> saveCheckStats(List<CheckStat> checkStats);

    ChequePrint saveChequePrint(ChequePrint data);

    List<BillChkDtl> saveBillChkDtl(List<BillChkDtl> dtlList);

    List<MoneyCheckPay> saveMoneyCheckPay(List<MoneyCheckPay> dtlList);
    
    List<ServiceCheckPay> saveServiceCheckPay(List<ServiceCheckPay> dtlList);
}
