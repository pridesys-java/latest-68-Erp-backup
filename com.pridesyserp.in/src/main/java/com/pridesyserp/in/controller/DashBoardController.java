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
@RestController(value = "DashBoardController")
@RequestMapping(value = {"/in/dashboard"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class DashBoardController extends BaseController {

    @Autowired
    INDashBoardService service;

    @RequestMapping("/func-get-stock-value")
    public AppResponse funcGetMaterialStockValue(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetMaterialStockValue(data));
    }

    @RequestMapping("/func-get-issue-pending")
    public AppResponse funcGetMaterialIssuePending(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetMaterialIssuePending(data));
    }

    @RequestMapping("/func-get-inventory-position")
    public AppResponse funcGetInventoryPosition(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetInventoryPosition(data));
    }

    @RequestMapping("/func-get-item-re-order")
    public AppResponse funcGetItemReorder(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetItemReorder(data));
    }

    @RequestMapping("/func-get-receive-over-due")
    public AppResponse funcGetReceiveOverDue(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetReceiveOverDue(data));
    }

    @RequestMapping("/func-get-expity-batch-status")
    public AppResponse funcGetExpiryBatchStatus(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetExpiryBatchStatus(data));
    }

    @RequestMapping("/func-get-stock-vs-consump")
    public AppResponse funcGetStockVsConsump(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetStockVsConsump(data));
    }

    @RequestMapping("/func-get-aging-status")
    public AppResponse funcGetAgingStatus(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetAgingStatus(data));
    }

    @RequestMapping("/func-get-top-issued-item")
    public AppResponse funcGetTopIssuedItems(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetTopIssuedItems(data));
    }

    @RequestMapping("/func-get-group-item")
    public AppResponse funcGetGroupItem(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetGroupItem(data));
    }

    @RequestMapping("/func-get-store-stock")
    public AppResponse funcGetStoreStock(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetStoreStock(data));
    }

    @RequestMapping("/func-get-store-stock-mn")
    public AppResponse funcGetStoreStockMn(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcGetStoreStockMn(data));
    }

    @RequestMapping("/func-get-expiry-batch-stock-mn")
    public AppResponse funcGetExpiryBatchStockMn(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcExpiryBatchStockMn(data));
    }

    @RequestMapping("/func-get-batch-upcoming-expired-mn")
    public AppResponse funcGetBatchUpcomingExpiredMn(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcBatchUpcomingExpiredMn(data));
    }

    @RequestMapping("/func-get-material-consump")
    public AppResponse funcMaterialConsump(@RequestBody INDashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(service.funcMaterialConsump(data));
    }

}
