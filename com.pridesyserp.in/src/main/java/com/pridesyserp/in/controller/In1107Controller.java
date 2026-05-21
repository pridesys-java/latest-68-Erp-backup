/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InLoanreq;
import com.pridesyserp.in.jpa.entity.InLoanreqdtl;
import com.pridesyserp.in.service.IN1107Service;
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
 * IN_1107 Loan Requisition
 */
@RestController(value = "In1107Controller")
@RequestMapping(value = { "/in/in1107" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1107Controller extends BaseController {

	@Autowired
	IN1107Service service;

	@RequestMapping("/save-loan-req")
	public AppResponse saveLoanReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLoanReq(data));
	}

	@RequestMapping("/remove-loan-req")
	public AppResponse deleteLoanReq(@RequestParam("REQ_NO") Long locNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteLoanReq(locNo));
	}

	@RequestMapping("/save-loan-req-dtl")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLoanReqDtl(dataList));
	}

	@RequestMapping("/save-approved")
	public AppResponse saveApprove(@RequestBody InLoanreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApprove(data));
	}

}
