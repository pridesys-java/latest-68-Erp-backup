/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1069Service;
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
 * IN_1069 Internal ISU MC
 */
@RestController(value = "In1069Controller")
@RequestMapping(value = { "/in/in1069" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1069Controller extends BaseController {

	@Autowired
	IN1069Service service;

	@RequestMapping("/save-internal-issue")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/remove-internal-issue")
	public AppResponse deleteByTrnNo(@RequestParam("TRN_NO") Long trnNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
	}

	@RequestMapping("/remove-internal-issue-dtl")
	public AppResponse deleteByTrndNo(@RequestParam("TRND_NO") Long trndNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
	}

	@RequestMapping("/proc-get-populated-batch")
	public AppResponse procGetPopulatedBatch(@RequestBody List<InTrndtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetPopulatedBatch(dataList));
	}

	@RequestMapping("/process-stock-qty")
	public AppResponse procGetStockQty(@RequestBody List<InTrndtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(dataList));
	}

}
