/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1034Dao;
import com.pridesyserp.ac.model.Chart;

import com.pridesyserp.ac.service.AC1034Service;
import com.pridesyserp.core.model.AppResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AC1034Controller")
@RequestMapping(value = {"/ac/ac1034"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1034Controller extends BaseController {

    

    private AC1034Dao dao;
    private AC1034Service service;
    private AuthService authService;

    @Autowired
    public AC1034Controller(AC1034Dao dao, AC1034Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping("/save-chart")
    public AppResponse saveTransactionChecking(@RequestBody List<Chart> chartList) {
        return AppResponse.build(HttpStatus.OK).body(dao.saveChartOfAccount(chartList));
    }
}
