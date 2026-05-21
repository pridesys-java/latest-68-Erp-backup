package com.pridesyserp.in.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InPurReqApproval;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.repo.InPurReqApprovalRepo;
import com.pridesyserp.in.service.IN1002Service;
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
 * @author Md. Meher Dewan
 */

@RestController(value = "In1002Controller")
@RequestMapping(value = { "/in/in1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1002Controller extends BaseController {

	@Autowired
	IN1002Service service;

	@Autowired
	InPurReqApprovalRepo approvalRepo;

	@Autowired
	ModelService modelService;

	@RequestMapping("/save-pur-req")
	public AppResponse saveInPurreq(@RequestBody Map<String, Object> request) {
		ObjectMapper objectMapper = new ObjectMapper();
		Long sqlState = Long.parseLong(request.get("SQL_STATE").toString());
		
		Map<String, Object> result = service.saveInPurreq(request);
		Map<String, Object> masterData = modelService.filterByEntity(result, InPurreq.class);
		
		InPurreq res = objectMapper.convertValue(masterData, InPurreq.class);

		if (sqlState == Model.SQL_STATE_INSERT) { // insert

			Map<String, Object> params = new HashMap<>();

			params.put("PREQ_NO", res.PREQ_NO);
			params.put("PREQ_FROM", res.PREQ_FROM);

			service.procPostInsert(params);

		}

		return AppResponse.build(HttpStatus.OK).body(result);
	}

	@RequestMapping("/update-preq-stat")
	public AppResponse updateReqStat(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.updateReqStat(data));
	}

	@RequestMapping("/remove-preq")
	public AppResponse delete(@RequestParam("PREQ_NO") Long reqNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deletePreq(reqNo));
	}

	@RequestMapping("/proc-approval")
	public AppResponse procApproval(@RequestBody InPurreq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procApproval(data));
	}

	@RequestMapping("/save-approval-path")
	public AppResponse saveMasterList(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
	}

	@RequestMapping("/proc-submit-pur-req")
	public AppResponse procSubmitPurReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.procSubmitPurReq(data));
	}

	@RequestMapping("/save-in-purchase-requisition")
	public AppResponse savePurchaseRequisition(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseRequisition(data));
	}
	
	@RequestMapping("/get-in-last-purchase-list")
	public AppResponse getInLastPurchaseList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.getInLastPurchaseList(data));
	}

}
