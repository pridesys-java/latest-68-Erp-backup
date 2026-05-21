/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1115Dao;
import com.pridesyserp.ac.service.AC1115Service;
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
@RestController(value = "AC1115Controller")
@RequestMapping(value = {"/ac/ac1115"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1115Controller extends BaseController {


    public static final String VOUCHER_CREATE = "/create-voucher";


    private AC1115Dao dao;
    private AC1115Service service;
    private AuthService authService;

    @Autowired
    public AC1115Controller(AC1115Dao _dao, AC1115Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

   
    @RequestMapping(VOUCHER_CREATE)
    public AppResponse creatVoucher(
            @RequestBody Map<String, Object> params
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.createVoucher(params, authService.getCompanyNo(), authService.getEmpNo()));
    }

    
}
