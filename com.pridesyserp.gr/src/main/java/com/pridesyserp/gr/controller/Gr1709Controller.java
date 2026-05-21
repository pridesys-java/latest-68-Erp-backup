/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1709Service;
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
@RestController(value = "Gr1709Controller")
@RequestMapping(value = {"/gr/gr1709"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1709Controller extends BaseController {

    @Autowired
    GR1709Service service;

    @RequestMapping("/one_color_multiple_part")
    public AppResponse one_colorMultiplePart(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.one_colorMultiplePart(data));
    }

    @RequestMapping("/plan-halt-grant-dtl")
    public AppResponse setPlanHaltGrantDtlMethod(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.setPlanHaltGrantDtlMethod(data));
    }

    @RequestMapping("/plan-halt-revoke-dtl")
    public AppResponse setPlanHaltRevokeDtlMethod(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.setPlanHaltRevokeDtlMethod(data));
    }

    @RequestMapping("/learning_curve_smv_insert")
    public AppResponse learningCurveSmvInsert(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.learningCurveSmvInsert(data));
    }

    @RequestMapping("/learning_curve_smv_update")
    public AppResponse learningCurveSmvUpdate(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.learningCurveSmvUpdate(data));
    }

    @RequestMapping("/learning_curve_smv_delete")
    public AppResponse learningCurveSmvDelete(@RequestBody Map<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.learningCurveSmvDelete(data));
    }
//
//    @RequestMapping("/save-post-voucher")
//    public AppResponse savePostVoucher(@RequestBody BillPaymentDto data) {
//        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
//    }
//
//    @RequestMapping("/remove-bill-payment")
//    public AppResponse delete(
//            @RequestParam("BILL_PAYNO") Long billPayno) {
//        return AppResponse.build(HttpStatus.OK).body(service.delete(billPayno));
//    }
}
