package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreqApproval;
import com.pridesyserp.hr.service.HR1205Service;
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
@RestController(value = "hr1205Controller")
@RequestMapping(value = {"/hr/hr1205"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1205Controller extends BaseController {

    @Autowired
    HR1205Service service;

    @RequestMapping("/proc-loan-status-update")
    public AppResponse procLoanStatusUpdate(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procLoanStatusUpdate(params));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanadvreqApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }
    @RequestMapping("/hr-loanadvreq-approval-list")
    public AppResponse hrLoanadvreqApprovalList(@RequestBody List<HrLoanadvreqApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrLoanadvreqApprovalList(data));
    }

    //#API_SECTION#

}
