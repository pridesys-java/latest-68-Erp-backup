/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrDocnameSetup;
import com.pridesyserp.gr.jpa.entity.GrPiDiscount;
import com.pridesyserp.gr.jpa.entity.GrSuppdoc;
import com.pridesyserp.gr.jpa.entity.GrSuppdocAttach;
import com.pridesyserp.gr.service.GR1834Service;
import java.util.List;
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
@RestController(value = "Gr1834Controller")
@RequestMapping(value = {"/gr/gr1834"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1834Controller extends BaseController {

    @Autowired
    GR1834Service service;

    @RequestMapping("/save-supp-doc")
    public AppResponse saveInvoice(@RequestBody GrSuppdoc data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSupDoc(data));
    }

    @RequestMapping("/remove-supp-doc")
    public AppResponse deleteWBysupDocNo(
            @RequestParam("SUPPDOC_NO") Long supDocNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteWBysupDocNo(supDocNo));
    }

    @RequestMapping("/remove-supp-invoice")
    public AppResponse deleteBySuppInvoiceNo(
            @RequestParam("SUPPINVOICE_NO") Long supInvoiceNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteBySuppInvoiceNo(supInvoiceNo));
    }

    @RequestMapping("/remove-supp-invoice-dtl")
    public AppResponse deleteByDtlSuppInvoiceNo(
            @RequestParam("SUPPINVOICEDTL_NO") Long supInvoiceDtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteByDtlSuppInvoiceNo(supInvoiceDtlNo));
    }

    @RequestMapping("/save-set-up")
    public AppResponse saveSetup(@RequestBody List<GrDocnameSetup> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSetup(dataList));
    }
    
    @RequestMapping("/save-pi-discount")
    public AppResponse savePiDiscount(@RequestBody List<GrPiDiscount> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.savePiDiscount(dataList));
    }
     @RequestMapping("/save-supp-doc-attach")
    public AppResponse saveSuppdocAttach(@RequestBody List<GrSuppdocAttach> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSuppdocAttach(dataList));
    }
    
     @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody GrSuppdoc data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }
    
      @RequestMapping("/proc-supp-doc-status")
    public AppResponse procPSuppDocStatus(@RequestBody GrSuppdoc data) {
        return AppResponse.build(HttpStatus.OK).body(service.procPSuppDocStatus(data));
    }
}
