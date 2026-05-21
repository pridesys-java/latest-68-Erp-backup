/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlBillcollection;
import com.pridesyserp.sl.service.SL1076Service;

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
 * Sales Invoice Collection(SL_1076)
 */
@RestController(value = "Sl1076Controller")
@RequestMapping(value = {"/sl/sl1076"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1076Controller extends BaseController {

    @Autowired
    SL1076Service service;

    @RequestMapping("/save-bill-collection")
    public AppResponse saveBillCollection(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBillCollection(data));
    }

    @RequestMapping("/remove-bill-collection")
    public AppResponse delete(@RequestParam("COLL_NO") Long collNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(collNo));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody SlBillcollection data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }
}
