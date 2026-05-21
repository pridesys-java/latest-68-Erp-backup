package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvPayOrder;
import com.pridesyserp.hr.jpa.entity.HrLoanadvpayApproval;
import com.pridesyserp.hr.service.HR1193Service;
import java.util.List;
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
 * @author rajuan
 */
@RestController(value = "Hr1193Controller")
@RequestMapping(value = {"/hr/hr1193"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1193Controller extends BaseController {

    @Autowired
    HR1193Service service;

    @RequestMapping("/save-loan-advance-pay-order")
    public AppResponse saveLoanAdvancePayOrder(@RequestBody HrLoanAdvPayOrder data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLoanAdvancePayOrder(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanadvpayApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(dataList));
    }

    @RequestMapping("/remove-pay-order")
    public AppResponse removePayOrder(@RequestBody HrLoanAdvPayOrder master) {
        return AppResponse.build(HttpStatus.OK).body(service.removePayOrder(master));
    }

    @RequestMapping("/proc-approve")
    public AppResponse procApprove(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procApprove(data));
    }

    @RequestMapping("/proc-send-to-approval")
    public AppResponse procSendToApproval(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procSendToApproval(data));
    }

    @RequestMapping("/hr-loanadvpay-approval-list")
    public AppResponse hrLoanadvpayApprovalList(@RequestBody List<HrLoanadvpayApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrLoanadvpayApprovalList(data));
    }

    //#API_SECTION#

}
