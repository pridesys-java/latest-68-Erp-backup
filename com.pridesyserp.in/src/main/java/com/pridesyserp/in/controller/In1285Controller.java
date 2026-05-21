package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.service.IN1285Service;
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
 * @author rajuanul
 */
@RestController(value = "In1285Controller")
@RequestMapping(value = { "/in/in1285" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1285Controller extends BaseController {

	@Autowired
	IN1285Service service;

	@RequestMapping("/save-requisition-approval")
	public AppResponse saveReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReq(data));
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
	public AppResponse saveReqApproval(@RequestBody InReqapproval data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReqApproval(data));
	}

	@RequestMapping("/remove-req")
	public AppResponse delete(@RequestParam("REQ_NO") Long locNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(locNo));
	}

	@RequestMapping("/save-req-dtl-srl")
	public AppResponse saveDtlSrl(@RequestBody List<InReqdtlSrl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlSrl(dataList));
	}

	@RequestMapping("/save-purchase-requisition")
	public AppResponse saveApproved(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseRequisition(data));
	}

	@RequestMapping("/save-purchase-requisition-dtl")
	public AppResponse savePurchaseRequisitionDtl(@RequestBody InPurreqdtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseRequisitionDtl(data));
	}

}
