/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlNegotiation;
import com.pridesyserp.sl.service.SL1015Service;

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
@RestController(value = "Sl1015Controller")
@RequestMapping(value = {"/sl/sl1015"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1015Controller extends BaseController {

    @Autowired
    SL1015Service service;

    @RequestMapping("/save-negotiation")
    public AppResponse saveSlNegotiation(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlNegotiation(data));
    }

    @RequestMapping("/remove-process-negotiation")
    public AppResponse processDeleteSlNegotiation(@RequestBody SlNegotiation data) {
        return AppResponse.build(HttpStatus.OK).body(service.processDeleteSlNegotiation(data));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody SlNegotiation data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/remove-negotiation")
    public AppResponse delete(@RequestParam("NEGOTIATION_NO") Long negoNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(negoNo));
    }

  @RequestMapping("/proc-get-nego-descr")
    public AppResponse procGetNegoDescr(@RequestBody SlNegotiation data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetNegoDescr(data));
    }

}
