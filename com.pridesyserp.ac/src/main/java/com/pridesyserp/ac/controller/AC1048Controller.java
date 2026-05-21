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

import com.pridesyserp.ac.dao.AC1048Dao;

import com.pridesyserp.ac.service.AC1048Service;

//import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1048Controller")
@RequestMapping(value = {"/ac/ac1048"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1048Controller extends BaseController {

    public static final String BUDGETS = "/get-budgets";
    public static final String BUDGETS_DETAILS = "/get-budgets-details";

    private AC1048Dao dao;
    private AC1048Service service;
    private AuthService authService;

    @Autowired
    public AC1048Controller(AC1048Dao dao, AC1048Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

   

}
