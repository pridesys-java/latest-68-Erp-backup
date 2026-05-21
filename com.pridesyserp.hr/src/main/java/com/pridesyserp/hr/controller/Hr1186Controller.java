/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAdvReqApproval;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvReqCom;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.service.HR1186Service;
import java.util.List;
import java.util.Map;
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
 * HR_hr1186 Monitoring & Approval
 */
@RestController(value = "Hrhr1186Controller")
@RequestMapping(value = {"/hr/hr1186"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1186Controller extends BaseController {

    @Autowired
    HR1186Service service;

    @RequestMapping("/proc-submit")
    public AppResponse procSubmit(@RequestBody Map<String, Object> data) {
        try {
            return AppResponse.build(HttpStatus.OK).body(service.procHodAdd(data));
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @RequestMapping("/proc-reject")
    public AppResponse procReject(@RequestBody Map<String, Object> data) {
        try {
            return AppResponse.build(HttpStatus.OK).body(service.procHodReject(data));
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrAdvReqApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }

    @RequestMapping("/save-loan-approval-committee")
    public AppResponse saveLoanApprovalCommittee(@RequestBody HrLoanAdvReqCom dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanApprovalCommittee(dataList));
    }

    @RequestMapping("/delete-loan-approval-committee-member")
    public AppResponse deleteLoanApprovalCommitteeMember(@RequestParam("id") Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteLoanApprovalCommitteeMember(id));

    }

    @RequestMapping("/delete-loan-approval-committee")
    public AppResponse deleteLoanApprovalCommittee(@RequestBody HrLoanAdvReqCom dataList) {
        try {
            return AppResponse.build(HttpStatus.OK).body(service.deleteLoanApprovalCommittee(dataList));
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @RequestMapping("/save-loan-advance-requisition")
    public AppResponse saveLoanAdvanceRequisition(@RequestBody List<HrLoanadvreq> dataList) {
        try {
            return AppResponse.build(HttpStatus.OK).body(service.saveLoanAdvanceRequisition(dataList));
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }
}
