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

import com.pridesyserp.ac.dao.AC1028Dao;
import com.pridesyserp.ac.model.RepSetup;

import com.pridesyserp.ac.service.AC1028Service;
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

@RestController(value = "AC1028Controller")
@RequestMapping(value = {"/ac/ac1028"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1028Controller extends BaseController {

    public static final String REPOSITORY_ADD = "/save-repository";
  public static final String REMOVE_EPOSITORY = "/remove-repository";
    private AC1028Dao dao;
    private AC1028Service service;
    private AuthService authService;

    @Autowired
    public AC1028Controller(AC1028Dao dao, AC1028Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(REPOSITORY_ADD)
    public AppResponse saveRepository(@RequestBody RepSetup repository) {
        return AppResponse.build(HttpStatus.OK).body(service.saveRepositorySetup(repository));
    }
    
     @RequestMapping(REMOVE_EPOSITORY)
    public AppResponse removRepo(
            @RequestParam(value = KEY.RP_NO) String rpNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.RepositoryDelete(rpNo));
    }

}
