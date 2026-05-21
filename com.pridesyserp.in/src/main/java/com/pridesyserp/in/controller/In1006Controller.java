/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1006Service;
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
 * IN_1006 Transfer
 */
@RestController(value = "In1006Controller")
@RequestMapping(value = {"/in/in1006"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1006Controller extends BaseController {

    @Autowired
    IN1006Service service;

    @RequestMapping("/save-transfer")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/save-item-srl")
    public AppResponse saveItemSrl(@RequestBody List<InItemsrl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
    }

    @RequestMapping("/remove-transfer")
    public AppResponse deleteByTrnNo(
            @RequestParam("TRN_NO") Long trnNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
    }

    @RequestMapping("/remove-internal-issue-dtl")
    public AppResponse deleteByTrndNo(
            @RequestParam("TRND_NO") Long trndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
    }

    @RequestMapping("/process-stock-qty")
    public AppResponse processItemSrlStock(@RequestBody InTrndtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(data));
    }
    
     @RequestMapping("/all-clear")
    public AppResponse deleteItemSrl(
            @RequestParam("TRND_NO") Long trndNo,
            @RequestParam("ITEM_NO") Long itemNo,
            @RequestParam("BATCH_NO") String batchNo,
            @RequestParam("SERIAL_NO") String serialNo,
            @RequestParam("TRN_BU") Long trnBu
            ) {
        return AppResponse.build(HttpStatus.OK).body(service.clearAll(trndNo, itemNo,batchNo,serialNo,trnBu));
    }
   
  

}

