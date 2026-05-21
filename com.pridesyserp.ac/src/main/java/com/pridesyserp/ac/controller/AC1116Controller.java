/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1116Dao;
import com.pridesyserp.ac.service.AC1116Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1116Controller")
@RequestMapping(value = {"/ac/ac1116"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1116Controller extends BaseController {

    public static final String DATA_BY_POST_STATUS = "/get-data-by-post-status";
    public static final String VOUCHER_CREATE = "/create-voucher";
    public static final String DATA = "/get-data";
    private AC1116Dao dao;
    private AC1116Service service;
    private AuthService authService;

    @Autowired
    public AC1116Controller(AC1116Dao _dao, AC1116Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

   

    @RequestMapping(VOUCHER_CREATE)
    public AppResponse creatVoucher(
            @RequestBody Map<String, Object> data
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.createVoucher(data));
    }

  
}
