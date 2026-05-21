/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.service.IN1007Service;
import java.util.HashMap;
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
@RestController(value = "In1007Controller")
@RequestMapping(value = { "/in/in1007" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1007Controller extends BaseController {

	@Autowired
	IN1007Service service;

	@Autowired
	ModelService modelService;

	@RequestMapping("/save-requisition")
	public AppResponse saveReq(@RequestBody Map<String, Object> data) {

		Long sqlState = Long.parseLong(data.get("SQL_STATE").toString());
		Map<String, Object> result = service.saveReq(data);

		Map<String, Object> masterData = modelService.filterByEntity(result, InReq.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InReq res = objectMapper.convertValue(masterData, InReq.class);

		if (sqlState == Model.SQL_STATE_INSERT) { // insert
			Map<String, Object> params = new HashMap<>();
			params.put("REQ_NO", res.REQ_NO);
			params.put("REQ_FROM", res.REQ_FROM);

			service.procPostInsert(params);
		}

		return AppResponse.build(HttpStatus.OK).body(result);
	}

	@RequestMapping("/proc-approved")
	public AppResponse procApproved(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procApproved(data));
	}

	@RequestMapping("/proc-create-forwarded")
	public AppResponse procrCreateForwardedReq(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procrCreateForwardedReq(data));
	}

	@RequestMapping("/remove-req")
	public AppResponse delete(@RequestParam("REQ_NO") Long reqNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(reqNo));
	}

	@RequestMapping("/remove-req-dtl")
	public AppResponse deleteDtl(@RequestParam("REQDTL_NO") Long reqDtlNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteDtl(reqDtlNo));
	}

	@RequestMapping("/save-req-dtl-srl")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlSrl(dataList));
	}

	@RequestMapping("/proc-submit-req")
	public AppResponse procSubmitReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.procSubmitReq(data));
	}

	@RequestMapping("/save-approval-path")
	public AppResponse saveMasterList(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
	}

}
