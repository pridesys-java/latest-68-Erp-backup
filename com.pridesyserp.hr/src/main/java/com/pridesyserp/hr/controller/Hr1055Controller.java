/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrReq;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.service.HR1055Service;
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
 * HR_1055 Requisition Approval
 */
@RestController(value = "Hr1055Controller")
@RequestMapping(value = {"/hr/hr1055"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1055Controller extends BaseController {

    @Autowired
    HR1055Service service;

    @RequestMapping("/save-req")
    public AppResponse save(@RequestBody HrReq data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/proc-req-status-update")
    public AppResponse processUpdateData(@RequestBody HrReq data) {
        return AppResponse.build(HttpStatus.OK).body(service.processUpdateData(data));
    }

    @RequestMapping("/sa-appset-approval-list")
    public AppResponse saAppsetApprovalList(@RequestBody List<SaAppsetApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saAppsetApprovalList(data));
    }

    //#API_SECTION#
}
