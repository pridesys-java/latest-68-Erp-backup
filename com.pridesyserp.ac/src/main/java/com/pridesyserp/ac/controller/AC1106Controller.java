/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1106Dao;
import com.pridesyserp.ac.service.AC1106Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1106Controller")
@RequestMapping(value = {"/ac/ac1106"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1106Controller extends BaseController {

  
    private AC1106Dao dao;
    private AC1106Service service;
    private AuthService authService;

    @Autowired
    public AC1106Controller(AC1106Dao _dao, AC1106Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

  
}
