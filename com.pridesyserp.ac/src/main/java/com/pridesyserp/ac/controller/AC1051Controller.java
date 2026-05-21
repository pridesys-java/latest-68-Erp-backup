/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1051Dao;
import com.pridesyserp.ac.model.QJournalSetup;
import com.pridesyserp.ac.service.AC1051Service;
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
 * @author pridesys
 */
@RestController(value = "AC1051Controller")
@RequestMapping(value = {"/ac/ac1051"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})

public class AC1051Controller {

    public static final String QUICK_JOURNAL_ADD = "/save-quick-journal";
    public static final String CREATE_AUTO_VOUCHER = "/create-auto-voucher";

    private AC1051Dao dao;
    private AC1051Service service;

    private AuthService authService;

    @Autowired
    public AC1051Controller(AC1051Dao _ac1051Dao, AC1051Service _service, AuthService _authService) {
        this.dao = _ac1051Dao;
        this.service = _service;
        this.authService = _authService;
    }

    @RequestMapping(QUICK_JOURNAL_ADD)
    public AppResponse saveQuickJournal(@RequestBody QJournalSetup qJSetup) {
        return AppResponse.build(HttpStatus.OK).body(service.saveQJournalSetup(qJSetup));
    }

    @RequestMapping(CREATE_AUTO_VOUCHER)
    public AppResponse createAutoVoucher(
            @RequestParam(value = KEY.QJ_NO) Long qjNno,
            @RequestParam(value = KEY.POST_DATE) Date postDate,
            @RequestParam(value = KEY.VTYPE_NO) Long vTypeNo,
            @RequestParam(value = KEY.V_BA_NO) Long vBaNo,
            @RequestParam(value = KEY.DESCR) String desc) {
        return AppResponse.build(HttpStatus.OK).body(dao.createAutoVoucher(qjNno, postDate, vTypeNo, desc, vBaNo, authService.getEmpNo(), authService.getCompanyNo()));
    }

    @RequestMapping("/remove-quick-journal")
    public AppResponse removeBank(
            @RequestParam(value = KEY.QJ_NO) String qjNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.qJournalDelete(qjNo));
    }

}
