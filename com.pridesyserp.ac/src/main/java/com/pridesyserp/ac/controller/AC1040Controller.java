/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.ac.dao.AC1040Dao;

import com.pridesyserp.ac.service.AC1040Service;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1040Controller")
@RequestMapping(value = {"/ac/ac1040"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1040Controller extends BaseController {

    public static final String REFERENCE_ADD = "/save-reference";
    public static final String REMOVE_REFERENCE = "/remove-reference";

    private AC1040Dao dao;
    private AC1040Service service;
    private AuthService authService;

    @Autowired
    public AC1040Controller(AC1040Dao dao, AC1040Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(REFERENCE_ADD)
    public AppResponse saveReference(@RequestBody Reference reference) {
        return AppResponse.build(HttpStatus.OK).body(service.saveReference(reference));
    }

    @RequestMapping(REMOVE_REFERENCE)
    public AppResponse removeReference(
            @RequestParam(value = KEY.REF_NO) String refNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.referenceDelete(refNo));
    }

}
