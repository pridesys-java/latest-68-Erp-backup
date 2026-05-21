/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.IN1027AssetDto;
import com.pridesyserp.in.jpa.entity.InFaAsset;
import com.pridesyserp.in.jpa.entity.InItemBarcode;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InItemsrl;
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
import com.pridesyserp.in.jpa.entity.InTrnlcm;

import java.text.ParseException;

/**
 *
 * IN_1027 Purchase
 */
@RestController(value = "In1027Controller")
@RequestMapping(value = { "/in/in1027" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1027Controller extends BaseController {

	@Autowired
	IN1027Service service;

	@RequestMapping("/save-purchase-receive")
	public AppResponse savePurchaseReceive(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.savePurchaseReceive(master));
	}
	
	@RequestMapping("/save-commission-receive")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.update(data));
	}

	@RequestMapping("/remove-commission-receive-dtl")
	public AppResponse deletedtl(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.deletedtl(data));
	}

	@RequestMapping("/remove-commission-receive")
	public AppResponse delete(@RequestBody InTrn data) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(data));

	}

	@RequestMapping("/process-item-srl-range-chk")
	public AppResponse processItemSrlRangeChk(@RequestBody InTrn data) {
		return AppResponse.build(HttpStatus.OK).body(service.processItemSrlRangeChk(data));
	}

	@RequestMapping("/proc-data-delete")
	public AppResponse processItemSrlRangeChk(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procDataDelete(data));
	}

	@RequestMapping("/proc-default-loc-qty-save")
	public AppResponse processDefaultLocQtySave(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.processDefaultLocQtySave(data));
	}

	@RequestMapping("/process-item-srl-location-chk")
	public AppResponse processItemSrlLocationChk(@RequestBody InLocation data) {
		return AppResponse.build(HttpStatus.OK).body(service.processItemSrlLocationChk(data));
	}

	@RequestMapping("/save-labtest-emp")
	public AppResponse saveLabtestEmp(@RequestBody List<InTrnLabtestEmp> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLabtest(dataList));
	}

	@RequestMapping("/save-trn-dtl-items")
	public AppResponse saveTrnDtlItems(@RequestBody List<InTrndtlitems> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTrnDtlItems(data));
	}

	@RequestMapping("/save-asset")
	public AppResponse saveAsset(@RequestBody List<IN1027AssetDto> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAsset(dataList));
	}

	@RequestMapping("/save-in-item-barcode")
	public AppResponse saveInItemBarcode(@RequestBody List<InItemBarcode> master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemBarcode(master));
	}

	@RequestMapping("/save-in-trnlcm")
	public AppResponse saveInTrnlcm(@RequestBody List<InTrnlcm> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInTrnlcm(dataList));
	}

	@RequestMapping("/save-item-cost")
	public AppResponse saveItemCost(@RequestBody List<InItemcost> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemCost(dataList));
	}
	
	@RequestMapping("/save-in-location")
	public AppResponse saveInLocation(@RequestBody List<InLocation> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInLocation(dataList));
	}
	
	@RequestMapping("/save-in-item-srl")
	public AppResponse saveInItemsrl(@RequestBody List<InItemsrl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemsrl(dataList));
	}

	@RequestMapping("/save-fixed-asset")
	public AppResponse saveFixedAsset(@RequestBody InFaAsset master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFixedAsset(master));
	}
	
	
}
