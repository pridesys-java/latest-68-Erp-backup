/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1129Dao;

import com.pridesyserp.ac.model.TrnDtl;

import com.pridesyserp.ac.service.AC1129Service;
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
@RestController(value = "AC1129Controller")
@RequestMapping(value = {"/ac/ac1129"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1129Controller extends BaseController {

    public static final String TRN_POST = "/get-trn-post";
    public static final String TRN_POST_BY_TRN_NO = "/get-trn-post-by-trn-no";
    public static final String POST_TRANSACTION_ALL = "/post-transaction-all";
    public static final String POST_TRANSACTION = "/post-transaction";
    public static final String TRN_DTLS_ADD = "/save-trn-dtls";
    private AC1129Dao dao;
    private AC1129Service service;
    private AuthService authService;

    @Autowired
    public AC1129Controller(AC1129Dao _dao, AC1129Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

   

    @RequestMapping(POST_TRANSACTION_ALL)
    public AppResponse postTransactionAll(
            @RequestParam(value = KEY.TRN_DATE_FROM) Date startDate,
            @RequestParam(value = KEY.TRN_DATE_TO) Date endDate,
            @RequestParam(value = KEY.POST_FLG) Long postFlag) {
        return AppResponse.build(HttpStatus.OK).body(dao.postTransactionAll(startDate, endDate, authService.getEmpNo(), authService.getCompanyNo(), postFlag));
    }

    @RequestMapping(POST_TRANSACTION)
    public AppResponse postTransaction(
            @RequestParam(value = KEY.TRN_DATE,required = false) Date trnDate,
            @RequestParam(value = KEY.CURR_BU) Long currBu,
            @RequestParam(value = KEY.TRN_NO) Long trnNo,
            @RequestParam(value = KEY.POST_FLG) Long postFlag,
            @RequestParam(value = KEY.POST_DATE,required = false) Date postDate,
            @RequestParam(value = KEY.REF_FLAG) Long refFlag) {
        return AppResponse.build(HttpStatus.OK).body(dao.postTransaction(trnDate, currBu, trnNo, authService.getEmpNo(), authService.getCompanyNo(), postFlag, postDate, refFlag));
    }

    @RequestMapping(TRN_DTLS_ADD)
    public AppResponse saveVoucherTypes(@RequestBody List<TrnDtl> trnDtls) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTrnDtl(trnDtls));
    }
}
