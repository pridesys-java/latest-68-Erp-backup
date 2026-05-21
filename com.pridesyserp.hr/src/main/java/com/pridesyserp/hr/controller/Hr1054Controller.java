/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrJobReqApproval;
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.jpa.entity.HrReq;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.service.HR1054Service;
import java.util.HashMap;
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
 * HR_1054 Requisition
 */
@RestController(value = "Hr1054Controller")
@RequestMapping(value = {"/hr/hr1054"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1054Controller extends BaseController {

    @Autowired
    HR1054Service service;

    @RequestMapping("/save-requisition")
    public AppResponse save(@RequestBody HrReq data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveReq(data));
    }

    @RequestMapping("/save-requisition-test")
    public AppResponse saveMap(@RequestBody HashMap<String,Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMap(data));
    }

    @RequestMapping("/remove-requisition")
    public AppResponse delete(@RequestParam("REQ_NO") Long reqNo) {
        return AppResponse.build(HttpStatus.OK).body(service.proceDelete(reqNo));
    }

//    @RequestMapping("/save-approval-path")
//    public AppResponse saveApprovalPath(@RequestBody List<HrJobReqApproval> data) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
//    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<SaAppsetApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }

    //#API_SECTION#
}
