/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrnLabtestEmp;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1027Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.in.jpa.entity.InTrndtlitems;
import com.pridesyserp.in.service.IN1314Service;
//#IMPORT_SECTION#

/**
 *
 * IN_1314
 */
@RestController(value = "In1314Controller")
@RequestMapping(value = { "/in/in1314" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1314Controller extends BaseController {

	@Autowired
	IN1314Service service;

	@RequestMapping("/save-commission-receive")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return service.save(data);
	}

//	@RequestMapping("/process-item-srl-range-chk")
//	public AppResponse processItemSrlRangeChk(@RequestBody InTrn data) {
//		return AppResponse.build(HttpStatus.OK).body(service.processItemSrlRangeChk(data));
//	}
//
//	@RequestMapping("/proc-data-delete")
//	public AppResponse processItemSrlRangeChk(@RequestBody InTrndtl data) {
//		return AppResponse.build(HttpStatus.OK).body(service.procDataDelete(data));
//	}
//
//	@RequestMapping("/proc-default-loc-qty-save")
//	public AppResponse processDefaultLocQtySave(@RequestBody Map<String, Object> data) {
//		return AppResponse.build(HttpStatus.OK).body(service.processDefaultLocQtySave(data));
//	}
//
//	@RequestMapping("/process-item-srl-location-chk")
//	public AppResponse processItemSrlLocationChk(@RequestBody InLocation data) {
//		return AppResponse.build(HttpStatus.OK).body(service.processItemSrlLocationChk(data));
//	}
//
//	@RequestMapping("/save-labtest-emp")
//	public AppResponse saveLabtestEmp(@RequestBody List<InTrnLabtestEmp> dataList) {
//		return AppResponse.build(HttpStatus.OK).body(service.saveLabtest(dataList));
//	}
//
//	@RequestMapping("/save-trn-dtl-items")
//	public AppResponse saveTrnDtlItems(@RequestBody List<InTrndtlitems> data) {
//		return AppResponse.build(HttpStatus.OK).body(service.saveTrnDtlItems(data));
//	}
//
//	@RequestMapping("/save-asset")
//	public AppResponse saveAsset(@RequestBody List<IN1027AssetDto> dataList) {
//		return AppResponse.build(HttpStatus.OK).body(service.saveAsset(dataList));
//	}

}
