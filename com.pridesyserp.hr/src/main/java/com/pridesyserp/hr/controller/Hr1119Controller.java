/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrManpowerReq;
import com.pridesyserp.hr.service.HR1119Service;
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
 * HR_1119 Manpower Strength Requisition
 */
@RestController(value = "Hr1119Controller")
@RequestMapping(value = {"/hr/hr1119"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1119Controller extends BaseController {
      @Autowired
    HR1119Service service;

    @RequestMapping("/save-manpower-req")
    public AppResponse save(@RequestBody HrManpowerReq data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
      @RequestMapping("/remove-manpower-req")
    public AppResponse delete(@RequestParam("MANPOWERREQ_NO") Long manpoerReqNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(manpoerReqNo));
    }
    
}
