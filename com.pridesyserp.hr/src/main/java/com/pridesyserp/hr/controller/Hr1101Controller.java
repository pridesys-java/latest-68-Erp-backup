/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrOtreqdtl;
import com.pridesyserp.hr.service.HR1101Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 *HR_1101 Over Time Approval
 */
@RestController(value = "Hr1101Controller")
@RequestMapping(value = {"/hr/hr1101"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1101Controller extends BaseController {

    @Autowired
    HR1101Service service;

    @RequestMapping("/save-ot-req-dtl")
    public AppResponse save(@RequestBody HrOtreqdtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/delete")
    public AppResponse delete(@RequestBody HrOtreqdtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
}
