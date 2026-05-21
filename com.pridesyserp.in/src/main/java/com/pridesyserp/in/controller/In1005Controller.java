package com.pridesyserp.in.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InWoapproval;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderAddCharge;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import com.pridesyserp.in.jpa.entity.InWorkorderdtlitems;
import com.pridesyserp.in.jpa.entity.InWoterm;
import com.pridesyserp.in.jpa.entity.InWotermSetup;
import com.pridesyserp.in.jpa.entity.InWotermTemplate;
import com.pridesyserp.in.service.IN1005Service;

import lombok.RequiredArgsConstructor;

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

@RestController(value = "In1005Controller")
@RequestMapping(value = { "/in/in1005" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class In1005Controller extends BaseController {

	private final IN1005Service service;
	private final ModelService modelService;

//	@RequestMapping("/save-in-work-order")
//	public AppResponse saveInWorkOrder(@RequestBody Map<String, Object> data) {
//		return AppResponse.build(HttpStatus.OK).body(service.saveInWorkOrder(data));
//	}

	@RequestMapping("/save-work-order")
	public AppResponse saveWorkorder(@RequestBody Map<String, Object> request) {

		ObjectMapper objectMapper = new ObjectMapper();
		Long sqlState = Long.parseLong(request.get("SQL_STATE").toString());

		Map<String, Object> result = service.workOrderMasterDtlSave(request);
		Map<String, Object> masterData = modelService.filterByEntity(result, InWorkorder.class);
		InWorkorder res = objectMapper.convertValue(masterData, InWorkorder.class);

		if (sqlState == Model.SQL_STATE_INSERT) { 
			service.procPostInsert(res.WO_NO, res.BU_NO);
		}

		return AppResponse.build(HttpStatus.OK).body(result);
	}

	@RequestMapping("/remove-wo")
	public AppResponse deleteWorkOrder(@RequestParam("WO_NO") Long woNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteWorkOrder(woNo));
	}

	@RequestMapping("/save-wo-term-template")
	public AppResponse saveInWotermTemplate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWotermTemplate(data));
	}

	@RequestMapping("/save-wo-term-set-up")
	public AppResponse saveInWotermSetup(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWotermSetup(dataList));
	}

	@RequestMapping("/save-wo-term")
	public AppResponse saveInWoterm(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWoterm(dataList));
	}

	@RequestMapping("/remove-wo-term-template")
	public AppResponse deleteWoTermTemplate(@RequestParam("TEMPLATE_NO") Long templateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteWoTermTemplate(templateNo));
	}

	@RequestMapping("/remove-wo-term")
	public AppResponse deleteWoTerm(@RequestParam("WO_NO") Long woNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByWo(woNo));
	}

	@RequestMapping("/save-wo-add-charge")
	public AppResponse saveInWoAddCharge(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWoChargeAdd(dataList));
	}

	@RequestMapping("/proc-get-vat-tax")
	public AppResponse procGetVatTaxVal(@RequestBody InWorkorderdtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetVatTaxVal(data));
	}

	@RequestMapping("/proc-submit-wo")
	public AppResponse procSubmit(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.procSubmit(data));
	}

	@RequestMapping("/save-approval-path")
	public AppResponse saveApprovalList(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
	}

	@RequestMapping("/save-wo-dtl-items")
	public AppResponse saveWoDtlItems(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveWoDtlItems(data));
	}

}
