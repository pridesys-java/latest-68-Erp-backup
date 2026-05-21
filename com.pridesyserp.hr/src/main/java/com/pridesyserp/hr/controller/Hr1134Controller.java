/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttnbonusadj;
import com.pridesyserp.hr.jpa.entity.HrHealthInsurance;
import com.pridesyserp.hr.service.HR1134Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1134 Attendance Bonus Adjustment
 */
@RestController(value = "Hr1134Controller")
@RequestMapping(value = {"/hr/hr1134"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1134Controller extends BaseController {

    @Autowired
    HR1134Service service;

    @RequestMapping("/save-attn-bonus")
    public AppResponse saveHealth(@RequestBody List<HrAttnbonusadj> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

}
