/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.IN1024AssetDto;
import com.pridesyserp.in.jpa.entity.InFaAsset;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1024Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * Opening Balance(IN_1024)
 */
@RestController(value = "In1024Controller")
@RequestMapping(value = { "/in/in1024" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1024Controller extends BaseController {

	@Autowired
	IN1024Service service;

	@RequestMapping("/save-opening-balance")
	public AppResponse save(@RequestBody Map<String, Object>  data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/save-item-batch-lot")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
	}

	@RequestMapping("/save-location")
	public AppResponse saveLocation(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
	}

	@RequestMapping("/remove-opening-balance-dtl")
	public AppResponse dltDtl(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.deletedtl(data));
	}

	@RequestMapping("/remove-opening-balance")
	public AppResponse delete(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(data));
	}

	@RequestMapping("/delete-location")
	public AppResponse deleteLocation(@RequestBody InLocation data) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteLocation(data));
	}

	@RequestMapping("/save-asset")
	public AppResponse saveAsset(@RequestBody List<IN1024AssetDto> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAsset(dataList));
	}

	@RequestMapping("/save-fixed-asset")
	public AppResponse saveFixedAsset(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFixedAsset(master));
	}

	@RequestMapping("/proc-data-delete")
	public AppResponse processItemSrlRangeChk(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procDataDelete(data));
	}

}
