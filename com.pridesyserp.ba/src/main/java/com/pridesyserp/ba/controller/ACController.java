/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.ACDao;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.constant.KEY;
import org.springframework.http.HttpStatus;

@RestController(value = "ACController")
@RequestMapping(value = {"/ba/ac"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class ACController extends BaseController {
 
    private final String AC_9914 = "/AC_9914";
    private final String AC_9915 = "/AC_9915";
    private final String AC_9916 = "/AC_9916";

    private ACDao dao;

    @Autowired
    public ACController(ACDao _dao) {
        this.dao = _dao;
    }

    @RequestMapping(AC_9914)
    public AppResponse getPayReceiveGraph(
            @RequestParam(value = KEY.PERIOD_DATE) String periodDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNO,
            @RequestParam(value = KEY.SESSION_ID) Long sessionID) {
        return AppResponse.build(HttpStatus.OK).body(dao.getPayReceiveGraph(periodDate, companyNO, sessionID));

    }

    
    @RequestMapping(AC_9915)
    public AppResponse getMonthlyPurchase(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMonthlyPurchase(startDate, endDate, companyNo));
    }
    @RequestMapping(AC_9916)
    public AppResponse getMonthlySales(
            @RequestParam(value = KEY.START_DATE) String startDate,
            @RequestParam(value = KEY.END_DATE) String endDate,
            @RequestParam(value = KEY.COMPANY_NO) Long companyNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMonthlySales(startDate, endDate, companyNo));
    }

}
