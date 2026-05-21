/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1121Dao;
import com.pridesyserp.ac.service.AC1121Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1121Controller")
@RequestMapping(value = {"/ac/ac1121"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1121Controller extends BaseController {

    public static final String DATA_BY_POST_STATUS = "/get-data-by-post-status";
    public static final String CREATE_VOUCHER = "/create-voucher";
    public static final String GET_DATA = "/get-data";
    private AC1121Dao dao;
    private AC1121Service service;
    private AuthService authService;

    @Autowired
    public AC1121Controller(AC1121Dao _dao, AC1121Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(CREATE_VOUCHER)
    public AppResponse creatVoucher(
            @RequestBody Map<String, Object> data
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.createVoucher(data));
    }

}
