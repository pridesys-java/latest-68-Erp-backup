/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1023Dao;
import com.pridesyserp.ac.model.BillChkDtl;
import com.pridesyserp.ac.model.CheckRegister;
import com.pridesyserp.ac.model.CheckStat;
import com.pridesyserp.ac.model.ChequeAuth;
import com.pridesyserp.ac.model.ChequePrint;
import com.pridesyserp.ac.model.MoneyCheckPay;
import com.pridesyserp.ac.model.ServiceCheckPay;
import com.pridesyserp.ac.service.AC1023Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1023Controller")
@RequestMapping(value = {"/ac/ac1023"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1023Controller extends BaseController {

    public static final String CHEQUE_AUTHOURS = "/get-cheque-autho";
    public static final String CHEQUE_TYPE = "/get-cheque-type";
    public static final String CHEQUES = "/get-cheques";
    public static final String CHEQUE_PREPARED = "/get-cheque-prepared";
    public static final String CHEQUE_REG_ADD = "/save-cheque-reg";
    public static final String CHEQUE_STAT_ADD = "/save-cheque-stat";
    public static final String CHEQUE_AUTHOUR_ADD = "/save-cheque-auth";
    public static final String CREATE_CHEQUE = "/create-cheque";
    public static final String PRE_UPDATING = "/pre-updating";
    public static final String OP_BALANCE = "/get-op-balance";
    public static final String CHEQUE_PRINT_ADD = "/save-cheque-print";
    public static final String BILL_CHK_ADD = "/save-bill-check";

    public static final String PROC_POST_VOUCHER = "/proc-post-voucher";

    private AC1023Dao dao;
    private AC1023Service service;
    private AuthService authService;

    @Autowired
    public AC1023Controller(AC1023Dao dao, AC1023Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(CHEQUE_REG_ADD)
    public AppResponse saveCheckRegisters(@RequestBody List<CheckRegister> checkRegisterList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCheckRegisters(checkRegisterList));
    }

    @RequestMapping(CHEQUE_STAT_ADD)
    public AppResponse saveCheckStats(@RequestBody List<CheckStat> chequeAStatsList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCheckStats(chequeAStatsList));
    }

    @RequestMapping(CHEQUE_AUTHOUR_ADD)
    public AppResponse saveChequeAuths(@RequestBody List<ChequeAuth> chequeAuthsList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveChequeAuths(chequeAuthsList));
    }

    @RequestMapping(CREATE_CHEQUE)
    public AppResponse createCheque(
            @RequestParam(value = KEY.FINAL_SETTLEMENT_TYPE, required = false) String finalsSettlementType,
            @RequestParam(value = KEY.FINAL_SETTLEMENT_DATE, required = false) Date settlementDate,
            @RequestParam(value = KEY.VOID_VOUCHER, required = false) Long voidVoucher,
            @RequestParam(value = KEY.V_NO, required = false) Long pvNo,
            @RequestParam(value = KEY.VOUCHERTYPE_NO, required = false) Long vTypeNo,
            @RequestParam(value = KEY.CHEQUE_NO, required = false) Long chekNo,
            @RequestParam(value = KEY.CHECKBOOK_ID, required = false) String chekBookId,
            @RequestParam(value = KEY.CHECK_ID, required = false) String chekId,//P_DIS_CHECKID
            @RequestParam(value = KEY.STATUS, required = false) String status,
            @RequestParam(name = "VOID_FLG", required = false) Long voidflag,
            @RequestParam(name = "SUM_AMT", required = false) Double sumAmt,
            @RequestParam(name = "MANUAL_FLG", required = false) Long manualFlag,
            @RequestParam(value = KEY.EXCHANGE_RATE, required = false) Double exchangRate,
            @RequestParam(value = KEY.ACTIVE_STATE, required = false) Long activeStat,
            @RequestParam(value = KEY.COST_NO, required = false) Long costNo,
            @RequestParam(value = KEY.BA_NO, required = false) Long baNo,
            @RequestParam(value = KEY.SIGNATORY_EMP_NO, required = false) Long sigEmpNo,
            @RequestParam(value = KEY.CUR_NO, required = false) Long curNo,
            @RequestParam(value = KEY.CHECK_STAT_NO, required = false) String chkStatNo,
            @RequestParam(value = KEY.CHECK_DATE, required = false) Date chkDate,
            @RequestParam(value = KEY.CHECK_AMT, required = false) Double chkAmt,
            @RequestParam(value = KEY.PREPARE_DATE, required = false) Date preparedDate,
            @RequestParam(value = KEY.DESCR, required = false) String desc,
            @RequestParam(value = KEY.CHEQUE_COMPANY_NO, required = false) Long chkCompany,
            @RequestParam(name = "PAY_TO_ACC_CHK", required = false) Long payToAccChk,
            @RequestParam(name = "TTL_AMOUNT_CHK", required = false) Long ttlAmountChk,
            @RequestParam(value = KEY.GL_POST, required = false) String glPost) {
        return AppResponse.build(HttpStatus.OK).body(dao.createCheque(finalsSettlementType, settlementDate, voidVoucher, pvNo,
                vTypeNo, chekNo, chekBookId, chekId, status, voidflag, sumAmt, manualFlag, exchangRate,
                activeStat, costNo, baNo, sigEmpNo, curNo, chkStatNo,
                chkDate, chkAmt, preparedDate, desc, chkCompany, payToAccChk, ttlAmountChk, glPost));

    }

    @RequestMapping(PRE_UPDATING)
    public AppResponse preUpdating(
            @RequestParam(value = KEY.POST_DATE) Date postDate,
            @RequestParam(value = KEY.V_NO) Long vNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.preUpdating(postDate, vNo));
    }

    @RequestMapping(OP_BALANCE)
    public AppResponse getOpeningBlance(
            @RequestParam(value = KEY.START_DATE) Date stSate,
            @RequestParam(value = KEY.END_DATE) Date endDate,
            @RequestParam(value = KEY.ACC_NO) Long accNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.getOpeningBlance(stSate, endDate, accNo));
    }

    @RequestMapping(CHEQUE_PRINT_ADD)
    public AppResponse saveChequePrint(@RequestBody ChequePrint data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveChequePrint(data));
    }

    @RequestMapping(BILL_CHK_ADD)
    public AppResponse saveBillChkDtl(@RequestBody List<BillChkDtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBillChkDtl(dataList));
    }

 

    @RequestMapping(PROC_POST_VOUCHER)
    public AppResponse processPostVoucher(
            @RequestParam(value = KEY.FINAL_SETTLEMENT_TYPE, required = false) String finalsSettlementType,
            @RequestParam(value = KEY.FINAL_SETTLEMENT_DATE, required = false) Date settlementDate,
            @RequestParam(value = KEY.VOUCHERTYPE_NO, required = false) Long vTypeNo,
            @RequestParam(value = KEY.CHEQUE_NO, required = false) Long chekNo,
            @RequestParam(value = KEY.CHECKBOOK_ID, required = false) String chekBookId,
            @RequestParam(value = KEY.CHECK_ID, required = false) String chekId,//P_DIS_CHECKID
            @RequestParam(name = "VOID_FLG", required = false) Long voidflag,
            @RequestParam(name = "MANUAL_FLG", required = false) Long manualFlag,
            @RequestParam(value = KEY.EXCHANGE_RATE, required = false) Double exchangRate,
            @RequestParam(value = KEY.ACTIVE_STATE, required = false) Long activeStat,
            @RequestParam(value = KEY.COST_NO, required = false) Long costNo,
            @RequestParam(value = KEY.BA_NO, required = false) Long baNo,
            @RequestParam(value = KEY.CUR_NO, required = false) Long curNo,
            @RequestParam(name = "CUR_NAME", required = false) String currName,
            @RequestParam(value = KEY.CHECK_STAT_NO, required = false) String chkStatNo,
            @RequestParam(value = KEY.CHECK_DATE, required = false) Date chkDate,
            @RequestParam(value = KEY.CHECK_AMT, required = false) Double chkAmt,
            @RequestParam(value = KEY.PREPARE_DATE, required = false) Date preparedDate,
            @RequestParam(value = KEY.DESCR, required = false) String desc,
            @RequestParam(name = "PAY_TO_ACC_NO", required = false) Long payToAccNo,
            @RequestParam(name = "PAY_TO_ACC_NAME", required = false) String payToName,
            @RequestParam(value = KEY.POST_DATE, required = false) Date postDate,
            @RequestParam(name = "CHECK_STATUS", required = false) String chkStatus,
            @RequestParam(value = KEY.GL_POST, required = false) String glPost) {
        return AppResponse.build(HttpStatus.OK).body(dao.postVoucher(finalsSettlementType, settlementDate,
                vTypeNo, chekNo, chekBookId, chekId, voidflag, manualFlag, exchangRate,
                activeStat, costNo, baNo, curNo, currName, chkStatNo,
                chkDate, chkAmt, preparedDate, desc, payToAccNo, payToName, postDate,chkStatus, glPost));

    }
    
     @RequestMapping("/save-money-check-pay")
    public AppResponse saveMoneyCheckPay(@RequestBody List<MoneyCheckPay> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMoneyCheckPay(dataList));
    }
    
     @RequestMapping("/save-service-check-pay")
    public AppResponse saveServiceCheckPay(@RequestBody List<ServiceCheckPay> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveServiceCheckPay(dataList));
    }

}
