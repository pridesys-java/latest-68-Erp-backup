/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;

import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.entity.GrPidtl;
import com.pridesyserp.gr.service.GR1842Service;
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
@RestController(value = "Gr1842Controller")
@RequestMapping(value = {"/gr/gr1842"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1842Controller extends BaseController {

    @Autowired
    GR1842Service service;

    @RequestMapping("/save-gr-pi")
    public AppResponse save(@RequestBody GrPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/save-aprove-status")
    public AppResponse saveAproveStatusSave(@RequestBody GrPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAproveStatusSave(data));
    }

    @RequestMapping("/remove-gr-pi")
    public AppResponse delete(
            @RequestParam("PI_NO") Long piNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(piNo));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody GrPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/proc-set-cntext")
    public AppResponse prcSetContext(@RequestBody GrPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.prcSetContext(data));
    }

    @RequestMapping("/gr-pi-single")
    public AppResponse grPiSingle(@RequestBody GrPi data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPiSingle(data));
    }

    @RequestMapping("/gr-pidtl-list")
    public AppResponse grPidtlList(@RequestBody List<GrPidtl> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grPidtlList(data));
    }

    //#API_SECTION#
}
