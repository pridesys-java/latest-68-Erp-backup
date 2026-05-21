package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Bank;

import com.pridesyserp.ac.dao.AC1003Dao;
import com.pridesyserp.ac.service.AC1003Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1003Controller")
@RequestMapping(value = {"/ac/ac1003"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1003Controller extends BaseController {

    public static final String BANK_ADD = "/save-bank";

    public static final String REMOVE_BANK = "/remove-bank";

    private AC1003Dao dao;
    private AC1003Service service;
    private AuthService authService;

    @Autowired
    public AC1003Controller(AC1003Dao dao, AC1003Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(BANK_ADD)
    public AppResponse saveBank(@RequestBody Bank bank) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBank(bank));
    }

    @RequestMapping(REMOVE_BANK)
    public AppResponse removeBank(
            @RequestParam(value = KEY.BANK_NO) String bankNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.bankDelete(bankNo));
    }

}
