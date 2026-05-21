/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
import com.pridesyserp.gr.jpa.entity.GrInvoiceaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrInvoicediscounthead;
import com.pridesyserp.gr.jpa.entity.GrInvoicesizedtl;
import com.pridesyserp.gr.service.GR1823Service;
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
@RestController(value = "Gr1823Controller")
@RequestMapping(value = {"/gr/gr1823"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1823Controller extends BaseController {

    @Autowired
    GR1823Service service;
    
    @RequestMapping("/save-invoice-master-dtl")
    public AppResponse saveInvoiceMasterDtl(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceMasterDtl(data));
    }
    
    @RequestMapping("/save-invoice-dtl-list")
    public AppResponse saveInvoiceDtl(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceDtl(data));
    }
    
    @RequestMapping("/save-invoice-discount-head-list")
    public AppResponse saveInvoiceDiscountHead(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceDiscountHead(data));
    }
    
    @RequestMapping("/save-invoice-addicol-list")
    public AppResponse saveInvoiceAddicol(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceAddicol(data));
    }

    @RequestMapping("/save-invoice")
    public AppResponse saveInvoice(@RequestBody GrInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoice(data));
    }

    @RequestMapping("/save-invoice-head")
    public AppResponse saveInvoiceHead(@RequestBody GrInvoiceaddicolhead data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInvoiceHead(data));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody GrInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/remove-invoice")
    public AppResponse delete(
            @RequestParam("IMPORT_NO") Long importNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(importNo));
    }

    @RequestMapping("/save-discount-head")
    public AppResponse saveDiscountHead(@RequestBody List<GrInvoicediscounthead> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveDiscountHead(dataList));
    }

    @RequestMapping("/save-addi-col-head")
    public AppResponse saveAddicoltHead(@RequestBody List<GrInvoiceaddicolhead> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAddicoltHead(dataList));
    }

    @RequestMapping("/save-size-dtl")
    public AppResponse saveSizeDtl(@RequestBody List<GrInvoicesizedtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSizeDtl(dataList));
    }

    @RequestMapping("/get-ait-sales-inv-value")
    public AppResponse getAitSalesInvValue(@RequestBody GrInvoice data) {
        return AppResponse.build(HttpStatus.OK).body(service.getAitSalesInvValue(data));
    }

    @RequestMapping("/update-invoice")
    public AppResponse updateInviice(
            @RequestParam("INVOICE_NO") Long invoiceNo,
            @RequestParam("POST_FLAG") Long postFlag) {
        return AppResponse.build(HttpStatus.OK).body(service.updateInviice(invoiceNo, postFlag));
    }
    
   
    
}
