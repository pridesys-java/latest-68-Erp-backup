package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.service.IN1310Service;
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
 * @author rajuanul
 */
@RestController(value = "In1310Controller")
@RequestMapping(value = { "/in/in1310" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1310Controller extends BaseController {

	@Autowired
	IN1310Service service;

	@RequestMapping("/save-requisition")
	public AppResponse saveReq(@RequestBody Map<String, Object> data) {

		long sqlState = Long.parseLong(data.get("SQL_STATE").toString());

		Map<String, Object> res = service.saveReq(data);

		if (sqlState == 1) { 
			Map<String, Object> params = new HashMap<>();

			params.put("REQ_NO", res.get("REQ_NO"));
			params.put("REQ_FROM", res.get("REQ_FROM"));

			service.procPostInsert(params);
		}

		return AppResponse.build(HttpStatus.OK).body(res);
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
	public AppResponse saveDeleveryRoll(@RequestBody List<InReqdtlSrl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlSrl(dataList));
	}

	@RequestMapping("/proc-submit-req")
	public AppResponse procSubmitReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.procSubmitReq(data));
	}

	@RequestMapping("/save-approval-path")
	public AppResponse saveMasterList(@RequestBody List<InReqapproval> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
	}

}
