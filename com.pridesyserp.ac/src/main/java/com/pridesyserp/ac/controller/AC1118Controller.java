/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1118Dao;
import com.pridesyserp.ac.service.AC1118Service;
import com.pridesyserp.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1118Controller")
@RequestMapping(value = {"/ac/ac1118"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1118Controller extends BaseController {

    public static final String DATA_BY_POST_STATUS = "/get-data-by-post-status";
    private AC1118Dao dao;
    private AC1118Service service;
    private AuthService authService;

    @Autowired
    public AC1118Controller(AC1118Dao _dao, AC1118Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

   

}
