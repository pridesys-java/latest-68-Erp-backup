/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1107Dao;
import com.pridesyserp.ac.service.AC1107Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.util.Map;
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
@RestController(value = "AC1107Controller")
@RequestMapping(value = {"/ac/ac1107"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1107Controller extends BaseController {

    public static final String VOUCHER_CREATE = "/create-voucher";

    private AC1107Dao dao;
    private AC1107Service service;
    private AuthService authService;

    @Autowired
    public AC1107Controller(AC1107Dao _dao, AC1107Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(VOUCHER_CREATE)
    public AppResponse creatVoucher(
            @RequestParam(value = KEY.BILL_NO, required = false ) Long billNo,
            @RequestParam(value = KEY.SUPPLIER_NO, required = false ) Long supplierNo,
            @RequestParam(value = KEY.INVOICE_VALUE, required = false ) Double invoiceValue,
            @RequestParam(value = KEY.POST_FLG, required = false ) Long postFlag,
            @RequestParam(value = KEY.V_NO, required = false ) Long vNo,            
           @RequestParam( name = "GL_POST_ENTRY_DATE", required = false) Date glpostEntryDate,
           @RequestParam( name = "GL_POST_DATE", required = false) Date glpostDate
           
       
         
    ) {

        return AppResponse.build(HttpStatus.OK).body(dao.createVoucher(billNo, supplierNo, invoiceValue, postFlag, vNo, glpostEntryDate,glpostDate, authService.getCompanyNo(), authService.getEmpNo()));

    }

}
