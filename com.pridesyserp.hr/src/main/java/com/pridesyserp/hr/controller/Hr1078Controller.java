/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.service.HR1078Service;
import java.sql.Date;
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
 * HR_1078 Promotion
 */
@RestController(value = "Hr1078Controller")
@RequestMapping(value = {"/hr/hr1078"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1078Controller extends BaseController {

    @Autowired
    HR1078Service service;

    @RequestMapping("/get-basic-gross")
    public AppResponse getBasicGross(
            @RequestParam(name = "EMP_NO", required = false) Long empNo,
            @RequestParam(name = "TRANSFER_DATE", required = false) Date transferDate,
            @RequestParam(name = "OLD_BASIC", required = false) Double oldBasic,
            @RequestParam(name = "BASIC", required = false) Double basic
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.getBasicGross(empNo, transferDate, oldBasic, basic));
    }

    @RequestMapping("/process-incr-record")
    public AppResponse processPreDelete(@RequestBody HrTransfer data) {
        return AppResponse.build(HttpStatus.OK).body(service.processIncrRecord(data));
    }

    @RequestMapping("/process-promotion")
    public AppResponse processPromotion(@RequestBody List<HrTransfer> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processPromotion(dataList));
    }

    @RequestMapping("/save-promotion")
    public AppResponse saveTransfer(@RequestBody List<HrTransfer> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTransfer(dataList));
    }

    @RequestMapping("/process-remove")
    public AppResponse processDelete(@RequestBody List<HrTransfer> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processDelete(dataList));
    }
}
