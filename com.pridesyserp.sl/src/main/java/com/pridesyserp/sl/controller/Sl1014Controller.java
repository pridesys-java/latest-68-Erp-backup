/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.dto.SL1014Dto;
import com.pridesyserp.sl.jpa.entity.SlInvoice;
import com.pridesyserp.sl.jpa.entity.SlInvoiceContract;
import com.pridesyserp.sl.service.SL1014Service;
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
 * SL_1014 Sales Invoice
 */
@RestController(value = "Sl1014Controller")
@RequestMapping(value = {"/sl/sl1014"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1014Controller extends BaseController {

    @Autowired
    SL1014Service service;

    @RequestMapping("/save-invoice")
    public AppResponse saveInvoice(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoice(data));
    }


    @RequestMapping("/remove-invoice")
    public AppResponse delete(@RequestParam("SI_NO") Long SiNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(SiNo));
    }

    @RequestMapping("/remove-voucher")
    public AppResponse deleteVoucher(@RequestBody SlInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteVoucher(data));

    }

    @RequestMapping("/save-gl-post")
    public AppResponse saveGlPost(@RequestBody SlInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveGlPost(data));

    }

    @RequestMapping("/save-post")
    public AppResponse savePost(@RequestBody SlInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePost(data));

    }

    @RequestMapping("/save-change")
    public AppResponse saveChange(@RequestBody SlInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveChange(data));
    }

    @RequestMapping("/save-invoice-contact")
    public AppResponse saveInvoiceContact(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceContact(dataList));
    }
    
    @RequestMapping("/save-sl-term-setup")
    public AppResponse saveSlTermSetup(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlTermSetup(dataList));
    }
    
    @RequestMapping("/save-sl-collection")
    public AppResponse saveSlCollection(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlCollection(dataList));
    }
    
    @RequestMapping("/save-sl-si-term")
    public AppResponse saveSlSiTermSetup(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlSiTermSetup(dataList));
    }
    
    
}
