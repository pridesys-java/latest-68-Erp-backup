/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.dao.AC1009Dao;
import com.pridesyserp.ac.model.RepSetup;

import com.pridesyserp.ac.service.AC1009Service;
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

@RestController(value = "AC1009Controller")
@RequestMapping(value = {"/ac/ac1009"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1009Controller extends BaseController {

    public static final String REPOSITORY_DETAILS = "/get-repository-details";
    public static final String SAVE_REPOSITORY = "/save-repository";
     public static final String REMOVE_REPOSITORY = "/remove-repository";

    private AC1009Dao dao;
    private AC1009Service service;
    private AuthService authService;

    @Autowired
    public AC1009Controller(AC1009Dao dao, AC1009Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(SAVE_REPOSITORY)
    public AppResponse saveRepository(@RequestBody RepSetup repository) {
        return AppResponse.build(HttpStatus.OK).body(service.saveRepositorySetup(repository));
    }
    
    @RequestMapping(REMOVE_REPOSITORY)
    public AppResponse removeBudget(
            @RequestParam(value = KEY.RP_NO) String rpNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.RepositoryDelete(rpNo));
    }

}
