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
import com.pridesyserp.in.service.IN1010Service;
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
 * IN_1010 DeliveryChalan
 */
@RestController(value = "In1010Controller")
@RequestMapping(value = {"/in/in1010"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1010Controller extends BaseController {

    @Autowired
    IN1010Service service;

    @RequestMapping("/save-delevery-chalan")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
     @RequestMapping("/save-location")
    public AppResponse saveorderTypeHead(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
    }
    
     @RequestMapping("/save-item-srl")
    public AppResponse saveItemSrl(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
    }

    @RequestMapping("/remove-delevery-chalan")
    public AppResponse deleteByTrnNo(
            @RequestParam("TRN_NO") Long trnNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
    }

    @RequestMapping("/remove-delevery-chalan-dtl")
    public AppResponse deleteByTrndNo(
            @RequestParam("TRND_NO") Long trndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
    }
    
    @RequestMapping("/process-item-srl-stock")
    public AppResponse processItemSrlStock(@RequestBody InTrn data) {
        return AppResponse.build(HttpStatus.OK).body(service.processItemSrlStock(data));
    }

}
