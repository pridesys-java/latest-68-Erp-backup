/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1036Dao;

import com.pridesyserp.ac.service.AC1036Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AC1036Controller")
@RequestMapping(value = {"/ac/ac1036"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1036Controller extends BaseController {

    public static final String SEARCH_DATA = "/get-search-data";

    private AC1036Dao dao;
    private AC1036Service service;
    private AuthService authService;

    @Autowired
    public AC1036Controller(AC1036Dao dao, AC1036Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(SEARCH_DATA)
    public AppResponse getSearchData(
            @RequestParam(value = KEY.V_ID) String vId,
            @RequestParam(value = KEY.P_NARRATION) String naration,
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String enddate,
            @RequestParam(value = KEY.ACC_NO) Long accNo,
            @RequestParam(value = KEY.CHEQUE_NO) Long chequeNo,
            @RequestParam(value = KEY.BANK_NAME) String bankName,
            @RequestParam(value = KEY.COST_NO) Long costNo,
            @RequestParam(value = KEY.BA_NO) Long baNo,
            @RequestParam(value = KEY.STATUS) int status
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.getSearchData(vId, naration, startDate,
                enddate, accNo, chequeNo, bankName, costNo, baNo, status));
    }

}
