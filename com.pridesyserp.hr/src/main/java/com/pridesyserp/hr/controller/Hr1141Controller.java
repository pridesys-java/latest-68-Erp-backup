/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1141Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1141 Attendance Upload
 */
@RestController(value = "Hr1141Controller")
@RequestMapping(value = {"/hr/hr1141"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1141Controller extends BaseController {

    @Autowired
    HR1141Service service;

    @RequestMapping("/save-attn-match")
    public AppResponse processMobileAlloance(
            @RequestBody Map<String, Object> params
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTempAttnMatch(params));
    }
     

}
//Long billNo,Long supplierNo,Double invoiceValue,Long postFlag,Long vNo,Date glpostEntryDate,Date glpostDate,Long companyNo, Long empNo