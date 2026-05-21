/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1128Service;
import java.sql.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1128 Attendance Bonus Process
 */
@RestController(value = "Hr1128Controller")
@RequestMapping(value = {"/hr/hr1128"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1128Controller extends BaseController {

    @Autowired
    HR1128Service service;

    @RequestMapping("/process-attn-bonus")
    public AppResponse processAttnBonus(
           @RequestParam(value = KEY.P_DATE) Date pDate
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.processAttnBonus(pDate));
    }

}
