/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.AcBudgethead;
import com.pridesyserp.in.jpa.entity.InPurapproval;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqStat;
import com.pridesyserp.in.service.IN1114Service;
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
 * @author LENOVO
 */
@RestController(value = "In1114Controller")
@RequestMapping(value = { "/in/in1114" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1114Controller extends BaseController {

	@Autowired
	IN1114Service service;

	@RequestMapping("/proc-direct-approval")
	public AppResponse saveDirectApproval(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procDirectApproval(data));
	}

	@RequestMapping("/save-approval")
	public AppResponse saveInPurapproval(@RequestBody InPurapproval data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPurapproval(data));
	}

	@RequestMapping("/save-pur-req")
	public AppResponse saveInPurreq(@RequestBody Map<String, Object> data) {
		return service.saveInPurreq(data);
	}

	@RequestMapping("/proc-budget-ledger")
	public AppResponse procBudgetLeadger(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procBudgetLeadger(data));
	}

	@RequestMapping("/proc-approval")
	public AppResponse procApproval(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procApproval(data));
	}

	@RequestMapping("/pur-req-status-update")
	public AppResponse purReqUpdateStatus(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.purReqUpdateStatus(data));
	}

	@RequestMapping("/update-work-order")
	public AppResponse updateWorkOrder(@RequestParam("PREQ_NO") Long preqNo) {
		return AppResponse.build(HttpStatus.OK).body(service.updateWorkOrder(preqNo));
	}

	@RequestMapping("/update-lc")
	public AppResponse updateLc(@RequestParam("PREQ_NO") Long preqNo) {
		return AppResponse.build(HttpStatus.OK).body(service.updateLc(preqNo));
	}

	@RequestMapping("/save-budget-head")
	public AppResponse saveBudgetHead(@RequestBody List<AcBudgethead> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBudgetHead(dataList));
	}

}
