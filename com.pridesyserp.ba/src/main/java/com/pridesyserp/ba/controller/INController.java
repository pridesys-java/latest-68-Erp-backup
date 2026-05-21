/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.INDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "INController")
@RequestMapping(value = {"/ba/in"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class INController {

    private static final String IN_9901 = "/IN_9901";
    private static final String IN_9902 = "/IN_9902";
    private static final String IN_9011 = "/IN_9011";
    private static final String IN_9012 = "/IN_9012";
    private INDao dao;

    @Autowired
    public INController(INDao _dao) {
        dao = _dao;
    }

    @RequestMapping(IN_9901)
    public AppResponse getStoreWiseValuation(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate) {
        return AppResponse.build(HttpStatus.OK).body(dao.getStoreWiseValuation(startDate, endDate));
    }

    @RequestMapping(IN_9902)
    public AppResponse getItemWiseValuation(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate) {
        return AppResponse.build(HttpStatus.OK).body(dao.getItemWiseValuation(startDate, endDate));
    }

    @RequestMapping(IN_9011)
    public AppResponse getTopProduct(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopProduct(startDate, endDate, companyNo));
    }
    @RequestMapping(IN_9012)
    public AppResponse getTopSupplier(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopSupplier(startDate, endDate, companyNo));
    }

}
