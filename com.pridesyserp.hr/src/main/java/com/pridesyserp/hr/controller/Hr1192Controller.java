package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvpayApproval;
import com.pridesyserp.hr.service.HR1192Service;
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
@RestController(value = "Hr1192Controller")
@RequestMapping(value = {"/hr/hr1192"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1192Controller extends BaseController {

    @Autowired
    HR1192Service service;

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanadvpayApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }

    @RequestMapping("/proc-loan-status-update")
    public AppResponse procLoanStatusUpdate(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procLoanStatusUpdate(data));
    }
    
    @RequestMapping("/hr-loanadvpayment-approval-list")
    public AppResponse hrLoanadvpaymentApprovalList(@RequestBody List<HrLoanadvpayApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrLoanadvpaymentApprovalList(data));
    }

    //#API_SECTION#

}
