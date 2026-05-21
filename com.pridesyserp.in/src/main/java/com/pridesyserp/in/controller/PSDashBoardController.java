/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.INDashBoard;
import com.pridesyserp.in.service.INDashBoardService;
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
@RestController(value = "PSDashBoardController")
@RequestMapping(value = {"/in/psdashboard"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class PSDashBoardController extends BaseController {

    @Autowired
    INDashBoardService service;

    @RequestMapping("/func-get-wo-summery")
    public AppResponse funcGetWoSummary(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetWoSummary(data));
    }

    @RequestMapping("/func-get-pur-req-status")
    public AppResponse funcGetPurReqStatus(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetPurReqStatus(data));
    }

    @RequestMapping("/func-get-pur-matrix")
    public AppResponse funcGetpurMatrix(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetpurMatrix(data));
    }

    @RequestMapping("/func-get-budget-purchase")
    public AppResponse funcGetBudgetVsPurchase(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetBudgetVsPurchase(data));
    }
    
      @RequestMapping("/func-get-wo-mrr")
    public AppResponse funcGetWotVsMrr(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetWotVsMrr(data));
    }

    @RequestMapping("/func-get-top-supp-return")
    public AppResponse funcGetTopSuppReturn(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetTopSuppReturn(data));
    }
    
     @RequestMapping("/func-get-delevery-over-due")
    public AppResponse funcGetDeleveryOverDue(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetDeleveryOverDue(data));
    }
    
      @RequestMapping("/func-get-stock-consumer")
    public AppResponse funcGetStockVsConsumer(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetStockVsConsumer(data));
    }


}
