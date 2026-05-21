package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffApproval;
import com.pridesyserp.hr.service.HR1194Service;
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
@RestController(value = "Hr1194Controller")
@RequestMapping(value = {"/hr/hr1194"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1194Controller extends BaseController {

    @Autowired
    HR1194Service service;

    @RequestMapping("/proc-loan-status-update")
    public AppResponse procLoanStatusUpdate(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procLoanStatusUpdate(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanadvoffApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }

    @RequestMapping("/hr-loanadvoff-approval-list")
    public AppResponse hrLoanadvoffApprovalList(@RequestBody List<HrLoanadvoffApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrLoanadvoffApprovalList(data));
    }

    //#API_SECTION#
}
