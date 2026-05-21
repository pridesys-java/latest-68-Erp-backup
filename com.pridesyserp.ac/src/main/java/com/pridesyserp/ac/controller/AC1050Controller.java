/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.dao.AC1050Dao;

import com.pridesyserp.ac.service.AC1050Service;
import com.pridesyserp.core.model.AppResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AC1050Controller")
@RequestMapping(value = {"/ac/ac1050"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1050Controller extends BaseController {

    private AC1050Dao dao;
    private AC1050Service service;
    private AuthService authService;

    @Autowired
    public AC1050Controller(AC1050Dao dao, AC1050Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping("/save-budget")
    public AppResponse saveBudget(@RequestBody Budget budget) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBudget(budget));
    }

}
