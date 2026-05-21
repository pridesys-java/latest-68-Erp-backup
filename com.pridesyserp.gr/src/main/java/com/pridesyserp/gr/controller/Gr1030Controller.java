/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.dto.BillPaymentDto;
import com.pridesyserp.gr.service.GR1030Service;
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
@RestController(value = "Gr1030Controller")
@RequestMapping(value = {"/gr/gr1030"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1030Controller extends BaseController {

    @Autowired
    GR1030Service service;

    @RequestMapping("/save-bill-payment")
    public AppResponse saveSlReturn(@RequestBody BillPaymentDto data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBillPayment(data));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody BillPaymentDto data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/remove-bill-payment")
    public AppResponse delete(
            @RequestParam("BILL_PAYNO") Long billPayno) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(billPayno));
    }
}
