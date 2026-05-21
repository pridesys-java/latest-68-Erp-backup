/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InCondition;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InLcCostdist;
import com.pridesyserp.in.jpa.entity.InOthercondition;
import com.pridesyserp.in.jpa.entity.InPurcondocument;
import com.pridesyserp.in.jpa.entity.InPurcontract;
import com.pridesyserp.in.service.IN1036Service;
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
 * IN_1036 Import LC
 */
@RestController(value = "In1036Controller")
@RequestMapping(value = { "/in/in1036" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1036Controller extends BaseController {

	@Autowired
	IN1036Service service;

	@RequestMapping("/save-pur-contract")
	public AppResponse savePurContact(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurContact(data));
	}

	@RequestMapping("/remove-pur-contract")
	public AppResponse delete(@RequestParam("PURCONTRACT_NO") Long purContactNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(purContactNo));
	}

	@RequestMapping("/remove-pur-contract-dtl")
	public AppResponse deleteDtl(@RequestParam("PURCONTDTL_NO") Long purContactDtlNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteDtl(purContactDtlNo));
	}

	@RequestMapping("/save-supp-off-update")
	public AppResponse saveSuppOffUpdatet(@RequestBody InPurcontract data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSuppOffUpdatet(data));
	}

	@RequestMapping("/save-process-approve")
	public AppResponse saveProcessApprove(@RequestBody InPurcontract data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveProcessApprove(data));
	}

	@RequestMapping("/save-inactive-stat")
	public AppResponse updateInactiveStat(@RequestParam("PURCONTRACT_NO") Long purContactNo,
			@RequestParam("INACTIVE_STAT") Long inactiveStat) {
		return AppResponse.build(HttpStatus.OK).body(service.updateInactiveStat(purContactNo, inactiveStat));
	}

	@RequestMapping("/save-post-voucher")
	public AppResponse savePostVoucher(@RequestBody InPurcontract data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
	}

	@RequestMapping("/get-supp-off-item")
	public AppResponse getSupOffItem(@RequestBody InPurcontract data) {
		return AppResponse.build(HttpStatus.OK).body(service.getSupOffItem(data));
	}

	@RequestMapping("/save-lc-cost-dist")
	public AppResponse saveLcCostDist(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLcCostDist(dataList));
	}

	@RequestMapping("/save-condition")
	public AppResponse saveInConditiont(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInCondition(dataList));
	}

	@RequestMapping("/save-other-condition")
	public AppResponse saveOtherCondition(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOtherCondition(dataList));
	}

	@RequestMapping("/save-item-cost")
	public AppResponse saveItemCost(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemCost(dataList));
	}

	@RequestMapping("/save-pure-document")
	public AppResponse savePurDocument(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurDocument(dataList));
	}

	@RequestMapping("/save-in-purconinsurance")
	public AppResponse saveInPurconinsurance(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPurconinsurance(data));
	}
	
	@RequestMapping("/save-in-purcontractlcm")
	public AppResponse saveInPurcontractlcm(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPurcontractlcm(data));
	}
	
	@RequestMapping("/save-in-purcontractaddicol")
	public AppResponse saveInPurcontractaddicol(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPurcontractaddicol(data));
	}
}
