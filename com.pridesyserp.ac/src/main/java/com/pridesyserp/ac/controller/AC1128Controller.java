/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1128Dao;
import com.pridesyserp.ac.model.Negotiation;
import com.pridesyserp.ac.service.AC1128Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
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
@RestController(value = "AC1128Controller")
@RequestMapping(value = {"/ac/ac1128"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1128Controller extends BaseController {

    public static final String CONTRACT = "/get-contract";
    public static final String NEGOTIATION = "/get-negotiation";
    public static final String NEGOTIATION_ADD = "/save-negotiation";
    public static final String FUND_DISTRIBUTION = "/get-fund-distribution";
    public static final String NEGO_FUND_REMOVE = "/remove-nego-fund";
    public static final String NEGOTIATION_UPDATE = "/update-negotiation";
    public static final String NEGOTIATION_BY_NEGO_NO_UPDATE = "/update-negotiation-by-nego-no";
    public static final String NEGOTIATION_REMOVE = "/remove-negotiation";
    private AC1128Dao dao;
    private AC1128Service service;
    private AuthService authService;

    @Autowired
    public AC1128Controller(AC1128Dao _dao, AC1128Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }


    @RequestMapping(NEGOTIATION_ADD)
    public AppResponse saveChart(@RequestBody Negotiation negotiation) {
        return AppResponse.build(HttpStatus.OK).body(service.saveNegotiation(negotiation));
    }

   

    @RequestMapping(NEGO_FUND_REMOVE)
    public AppResponse removeNegoFund(
            @RequestParam(value = KEY.NEGOTIATION_NO) Long negoNo
    ) {
        dao.removeNegoFund(negoNo);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(NEGOTIATION_UPDATE)
    public AppResponse updateNegotiation(
            @RequestParam(value = KEY.POST_DATE) Date postDate,
            @RequestParam(value = KEY.NEGOTIATION_NO) Long negoNo
    ) {
        dao.updateNegotiation(postDate, negoNo);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(NEGOTIATION_BY_NEGO_NO_UPDATE)
    public AppResponse updateNegotiation(@RequestParam(value = KEY.NEGOTIATION_NO) Long negoNo) {
        dao.updateNegotiationByNegoNo(negoNo);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(NEGOTIATION_REMOVE)
    public AppResponse negoDelete(
            @RequestParam(value = KEY.NEGOTIATION_NO) String negoNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.negoDelete(negoNo));
    }
}
