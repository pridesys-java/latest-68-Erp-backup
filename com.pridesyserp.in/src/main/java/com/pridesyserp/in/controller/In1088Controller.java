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
import com.pridesyserp.in.service.IN1088Service;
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
 * @author LENOVO
 */
@RestController(value = "In1088Controller")
@RequestMapping(value = {"/in/in1088"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1088Controller extends BaseController {

    @Autowired
    IN1088Service service;

    @RequestMapping("/save-internal-receive")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

   

    @RequestMapping("/remove-item-srl")
    public AppResponse deleteItemSrl(@RequestBody InItemsrl data) {
        service.deleteItemSrl(data);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping("/remove-internal-receive")
    public AppResponse deleteByTrnNo(
            @RequestParam("TRN_NO") Long trnNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
    }

    @RequestMapping("/remove-Internal-receive-dtl")
    public AppResponse deleteByTrndNo(
            @RequestParam("TRND_NO") Long trndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
    }

    @RequestMapping("/process-item-srl-stock")
    public AppResponse processItemSrlStock(@RequestBody InTrndtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.processItemSrlStock(data));
    }


    
    @RequestMapping("/process-stock-qty")
    public AppResponse procGetStockQty(@RequestBody List<InTrndtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(dataList));
    }
    
     @RequestMapping("/remove-all-clear")
    public AppResponse deleteItemSrl(
            @RequestParam("TRND_NO") Long trndNo,
            @RequestParam("ITEM_NO") Long itemNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteItemSrl(trndNo, itemNo));
    }
    
    
     @RequestMapping("/clear-item-srl")
    public AppResponse procfabSrl3DataDelete(@RequestBody InItemsrl data) {
        return AppResponse.build(HttpStatus.OK).body(service.clearData(data));
    }
    
     
}
