package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.service.HR1182Service;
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
 * @author rajuan
 */
@RestController(value = "Hr1182Controller")
@RequestMapping(value = {"/hr/hr1182"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1182Controller extends BaseController {

    @Autowired
    HR1182Service service;

    @RequestMapping("/save-loan-app")
    public AppResponse saveLoanApplication(@RequestBody HrLoanadvreq data) {

        return AppResponse.build(HttpStatus.OK).body(service.saveLoanRequsition(data));
    }

    @RequestMapping("/remove-loan-app")
    public AppResponse deleteApplication(@RequestParam("LOANADVREQ_NO") Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMaster(id));
    }

    @RequestMapping("/send-otp")
    public AppResponse sendOtp(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.sendOtp(data));
    }

    @RequestMapping("/verify-otp")
    public AppResponse verifyOTP(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.verifyOTP(data));
    }

    @RequestMapping("/sub-unsub-loanreq")
    public AppResponse subUnsubLoanReq(@RequestBody Map<String, Object> data) {

        return AppResponse.build(HttpStatus.OK).body(service.subUnsubLoanReq(data));
    }

}
