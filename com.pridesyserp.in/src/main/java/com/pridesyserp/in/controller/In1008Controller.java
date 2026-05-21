/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.service.IN1008Service;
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
 * IN_1008 Requisition Approval
 */
@RestController(value = "In1008Controller")
@RequestMapping(value = { "/in/in1008" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1008Controller extends BaseController {

	@Autowired
	IN1008Service service;

	@RequestMapping("/save-requisition-approval")
	public AppResponse saveReq(@RequestBody Map<String, Object> data) {
		try {
			data = service.saveReq(data);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return AppResponse.build(HttpStatus.OK).body(data);
	}

	@RequestMapping("/proc-get-task-list")
	public AppResponse procGetTaskList(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetTaskList(data));
	}

	@RequestMapping("/proc-req-status-update")
	public AppResponse procrReqStatusUpdate(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procrReqStatusUpdate(data));
	}

	@RequestMapping("/save-req-approval")
	public AppResponse saveReqApproval(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReqApproval(data));
	}

	@RequestMapping("/remove-req")
	public AppResponse delete(@RequestParam("REQ_NO") Long locNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(locNo));
	}

	@RequestMapping("/save-req-dtl-srl")
	public AppResponse saveDtlSrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlSrl(dataList));
	}

	@RequestMapping("/save-purchase-requisition")
	public AppResponse saveApproved(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseRequisition(data));
	}

	@RequestMapping("/save-purchase-requisition-dtl")
	public AppResponse savePurchaseRequisitionDtl(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseRequisitionDtl(data));
	}

}
