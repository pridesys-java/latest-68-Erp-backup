/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1028Service;
import java.util.List;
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
 * IN_1028 Internal issue
 */
@RestController(value = "In1028Controller")
@RequestMapping(value = {"/in/in1028"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1028Controller extends BaseController {

    @Autowired
    IN1028Service service;

    @RequestMapping("/save-internal-issue-master-dtl")
    public AppResponse saveInternalIssueMasterDtl(@RequestBody Map<String, Object> request) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInternalIssueMasterDtl(request));
    }
    
    @RequestMapping("/save-internal-issue")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.update(data));
    }

    @RequestMapping("/save-location")
    public AppResponse saveorderTypeHead(@RequestBody List<InLocation> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
    }

    @RequestMapping("/save-item-srl")
    public AppResponse saveItemSrl(@RequestBody List<InItemsrl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
    }

    @RequestMapping("/remove-internal-issue")
    public AppResponse deleteByTrnNo(
            @RequestParam("TRN_NO") Long trnNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
    }

    @RequestMapping("/remove-internal-issue-dtl")
    public AppResponse deleteByTrndNo(
            @RequestParam("TRND_NO") Long trndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
    }

    @RequestMapping("/process-item-srl-stock")
    public AppResponse processItemSrlStock(@RequestBody InTrndtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.processItemSrlStock(data));
    }

    @RequestMapping("/process-stock-qty")
    public AppResponse procGetStockQty(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(dataList));
    }

    @RequestMapping("/remove-all-clear")
    public AppResponse deleteItemSrl(
            @RequestParam("TRND_NO") Long trndNo,
            @RequestParam("ITEM_NO") Long itemNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteItemSrl(trndNo, itemNo));
    }

    @RequestMapping("/proc-get-batch-info")
    public AppResponse procTest(@RequestBody InTrn data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetBatchInfo(data));
    }

    @RequestMapping("/proc-update-gate-pass-flag")
    public AppResponse procUpdateGatePassFlag(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procUpdateGatePassFlag(data));
    }

    @RequestMapping("/proc-req-settlement")
    public AppResponse procReqSettlement(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procReqSettlement(data));
    }

    @RequestMapping("/proc-default-loc-qty-save")
    public AppResponse procDfaultLocQtySave(@RequestParam("TRN_NO") Long TRN_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.procDfaultLocQtySave(TRN_NO));
    }

}
