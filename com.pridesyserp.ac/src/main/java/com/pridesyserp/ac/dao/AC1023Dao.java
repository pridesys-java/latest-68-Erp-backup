/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.BillChkDtl;
import com.pridesyserp.ac.model.CheckRegister;
import com.pridesyserp.ac.model.CheckStat;
import com.pridesyserp.ac.model.ChequeAuth;
import com.pridesyserp.ac.model.ChequePrint;
import com.pridesyserp.ac.model.MoneyCheckPay;
import com.pridesyserp.ac.model.ServiceCheckPay;
import java.sql.Date;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1023Dao {

    Map createCheque(String finalsSettlementType, Date settlementDate, Long voidVoucher, Long vNo,
            Long vTypeNo, Long chekNo, String chekBookId, String disChecked, String status, Long voidFlag,
            Double sumAmt, Long manualFlag, Double exchangRate,
            Long activeStat, Long costNo, Long baNo, Long sigEmpNo, Long curNo, String chkStatNo,
            Date chkDate, Double chkAmt, Date preparedDate, String desc, Long chkCompany, Long payToaccnoChk,
            Long payToaAmountChk, String glPost);

    CheckRegister saveCheckRegisters(CheckRegister chkRegister);

    CheckStat saveCheckStats(CheckStat checkStat);

    ChequeAuth saveChequeAuths(ChequeAuth chequeAuth);

    Map preUpdating(Date glPostDate, Long vNo);

    Map getOpeningBlance(Date stDate, Date endDate, Long accNo);

    ChequePrint saveChequePrint(ChequePrint data);

    BillChkDtl saveBillChkDtl(BillChkDtl data);

    Map processPostVoucher(CheckRegister master);

    Map procCreateCheque(CheckRegister master);

    Map postVoucher(String finalsSettlementType, Date settlementDate, Long vTypeNo, Long chekNo, String chekBookId, String disChecked, Long voidFlag,
            Long manualFlag, Double exchangRate, Long activeStat, Long costNo, Long baNo, Long curNo, String curName, String chkStatNo,
            Date chkDate, Double chkAmt, Date preparedDate, String desc, Long payToaccno, String payToName, Date postDate, String chkStatus, String glPost);

    MoneyCheckPay saveMoneyCheckPay(MoneyCheckPay data);

    ServiceCheckPay saveServiceCheckPay(ServiceCheckPay data);

}
