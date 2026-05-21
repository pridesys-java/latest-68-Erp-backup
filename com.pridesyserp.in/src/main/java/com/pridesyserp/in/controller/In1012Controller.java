/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;


import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.AcMoneyAdjust;
import com.pridesyserp.in.jpa.entity.InBill;
import com.pridesyserp.in.service.IN1012Service;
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
 * IN_1012 Supplier Bill
 */
@RestController(value = "In1012Controller")
@RequestMapping(value = {"/in/in1012"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1012Controller extends BaseController {

    @Autowired
    IN1012Service service;

    @RequestMapping("/save-bill")
    public AppResponse saveBill(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBill(data));
    }

    @RequestMapping("/remove-bill")
    public AppResponse delete(
            @RequestParam("BILL_NO") Long billNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(billNo));
    }

    @RequestMapping("/save-post-approved")
    public AppResponse savePostApproved(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostApproved(data));
    }

    @RequestMapping("/save-post-audit")
    public AppResponse savePostAudit(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostAudit(data));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/get-bill-value")
    public AppResponse getBillValue(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.getBillValue(data));
    }

    @RequestMapping("/get-value")
    public AppResponse getValue(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.getValue(data));
    }
    
    @RequestMapping("/save-loan-bill")
    public AppResponse saveLoanBill(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanBill(dataList));
    }
    
     @RequestMapping("/proc-send-to-coll")
    public AppResponse procSendtoColl(@RequestBody InBill data) {
        return AppResponse.build(HttpStatus.OK).body(service.procSendtoColl(data));
    }
}
