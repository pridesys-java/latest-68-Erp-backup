package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.StatementMstrSetup;
import com.pridesyserp.ac.dao.AC1011Dao;

import com.pridesyserp.ac.service.AC1011Service;
import com.pridesyserp.core.model.AppResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1011Controller")
@RequestMapping(value = {"/ac/ac1011"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1011Controller extends BaseController {

   
    public static final String STATEMENT_ADD = "/save-statement";

    private AC1011Dao dao;
    private AC1011Service service;
    private AuthService authService;

    @Autowired
    public AC1011Controller(AC1011Dao _dao, AC1011Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }
    //private AuthService authService;

   

    @RequestMapping(STATEMENT_ADD)
    public AppResponse saveStatementmstr(@RequestBody StatementMstrSetup statementMstrSetup) {
        return AppResponse.build(HttpStatus.OK).body(service.saveStatementmstr(statementMstrSetup));
    }
}
