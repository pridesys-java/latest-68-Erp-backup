/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAllowdedExcp;
import com.pridesyserp.hr.service.HR1164Service;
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
 *HR_1164	Allowance and Deduction Exception
 */
@RestController(value = "Hr1164Controller")
@RequestMapping(value = {"/hr/hr1164"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1164Controller extends BaseController {

    @Autowired
    HR1164Service service;

    @RequestMapping("/save-allowed-excp")
    public AppResponse saveAllowdedExcp(@RequestBody List<HrAllowdedExcp> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAllowdedExcp(dataList));
    }

}
