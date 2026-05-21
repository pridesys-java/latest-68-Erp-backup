/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1056Dao;
import com.pridesyserp.ac.model.BudgetTransfer;

import com.pridesyserp.ac.service.AC1056Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.List;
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
@RestController(value = "AC1056Controller")
@RequestMapping(value = {"/ac/ac1056"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1056Controller extends BaseController {

    public static final String BUDGET_ACCEPT_UPDATE = "/update-budget-accept";

    private AC1056Dao dao;
    private AC1056Service service;
    private AuthService authService;

    @Autowired
    public AC1056Controller(AC1056Dao _dao, AC1056Service _service, AuthService authService) {

        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(BUDGET_ACCEPT_UPDATE)
    public AppResponse updateBudgetAccept(
            @RequestParam(value = KEY.BUDGET_TRANSFER_NO) Long bdTransNo,
            @RequestParam(value = KEY.ACCEPT_COMMENTS) String accComment,
            @RequestParam(value = KEY.POST_FLG) Long flag) {
        dao.updateBudgetAccept(bdTransNo, accComment, authService.getEmpNo(), flag, authService.getCompanyNo());
        return AppResponse.build(HttpStatus.OK);
    }

}
