/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlPi;
import com.pridesyserp.sl.jpa.entity.SlPidtl;
import com.pridesyserp.sl.jpa.entity.SlTermsetup;
import com.pridesyserp.sl.service.SL1073Service;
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
@RestController(value = "Sl1073Controller")
@RequestMapping(value = {"/sl/sl1073"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1073Controller extends BaseController {

    @Autowired
    SL1073Service service;

    @RequestMapping("/save-proforma-invoice")
    public AppResponse saveProformaInvoice(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveProformaInvoice(data));
    }

    @RequestMapping("/save-proforma-invoice-dtl")
    public AppResponse saveProformaInvoiceDtl(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveProformaInvoiceDtl(data));
    }
      @RequestMapping("/save-term-set-up")
    public AppResponse saveInvoiceContact(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTermSetup(dataList));
    }

    @RequestMapping("/remove-proforma-invoice")
    public AppResponse delete(@RequestParam("PI_NO") Long piNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(piNo));
    }

    @RequestMapping("/remove-proforma-invoice-dtl")
    public AppResponse deleteDtk(@RequestParam("PIDTL_NO") Long piDtlN0) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteDtl(piDtlN0));
    }

    @RequestMapping("/prc-create-lc")
    public AppResponse procCreateLc(@RequestBody SlPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.procCreateLc(data));

    }

    @RequestMapping("/save-approve-flag")
    public AppResponse saveApproveFlag(@RequestBody SlPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApproveFlag(data));

    }

  

}
