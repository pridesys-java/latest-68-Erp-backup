/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.SLDao;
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
@RestController(value = "SLController")
@RequestMapping(value = {"/ba/sl"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class SLController {

    private static final String SL_9011 = "/SL_9011";
    private static final String SL_9012 = "/SL_9012";
    private static final String SL_9013 = "/SL_9013";
    private static final String SL_9014 = "/SL_9014";
    private static final String SL_9015 = "/SL_9015";

    private SLDao dao;

    @Autowired
    public SLController(SLDao _dao) {
        dao = _dao;
    }

    @RequestMapping(SL_9011)
    public AppResponse getTopCustomer(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopCustomer(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(SL_9012)
    public AppResponse getTopProduct(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "10") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopProduct(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(SL_9013)
    public AppResponse getTopSalesPersonByOrder(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo,
            @RequestParam(value = KEY.RANK, defaultValue = "5") String rank) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopSalesPersonByOrder(startDate, endDate, companyNo, rank));
    }

    @RequestMapping(SL_9014)
    public AppResponse getTopSalesPersonByDc(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getTopSalesPersonByDc(startDate, endDate, companyNo));
    }
    @RequestMapping(SL_9015)
    public AppResponse getDeliveryAmountByOrder(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getDeliveryAmountByOrder(startDate, endDate, companyNo));
    }

}
