package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffApproval;
import com.pridesyserp.hr.jpa.entity.HrLoanadvoffOrder;
import com.pridesyserp.hr.service.HR1191Service;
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
@RestController(value = "Hr1191Controller")
@RequestMapping(value = {"/hr/hr1191"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1191Controller extends BaseController{

    @Autowired
    HR1191Service service;

    @RequestMapping("/save-office-order")
    public AppResponse saveOfficeOrder(@RequestBody HrLoanadvoffOrder data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveOfficeOrder(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanadvoffApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }

    @RequestMapping("/remove-office-order")
    public AppResponse removeOfficeOrder(@RequestBody HrLoanadvoffOrder master) {
        return AppResponse.build(HttpStatus.OK).body(service.removeOfficeOrder(master));
    }

    @RequestMapping("/proc-approve")
    public AppResponse procSubmit(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procApprove(data));
    }

    @RequestMapping("/proc-send-to-approval")
    public AppResponse procSendToApproval(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procSendToApproval(data));
    }
}
