/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1100Service;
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

@RestController
@RequestMapping(value = { "/in/in1100" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1100Controller extends BaseController {

	@Autowired
	IN1100Service service;

	@RequestMapping("/save-internal-consumption")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/save-location")
	public AppResponse saveorderTypeHead(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
	}

	@RequestMapping("/save-item-srl")
	public AppResponse saveItemSrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
	}

	@RequestMapping("/remove-item-srl")
	public AppResponse deleteItemSrl(@RequestBody InItemsrl data) {
		service.deleteItemSrl(data);
		return AppResponse.build(HttpStatus.OK);
	}

	@RequestMapping("/remove-internal-consumption")
	public AppResponse deleteByTrnNo(@RequestParam("TRN_NO") Long trnNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrnNo(trnNo));
	}

	@RequestMapping("/remove-internal-consumption-dtl")
	public AppResponse deleteByTrndNo(@RequestParam("TRND_NO") Long trndNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByTrndNo(trndNo));
	}

	@RequestMapping("/process-get-stock-qty")
	public AppResponse procGetStockQty(@RequestBody InTrndtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(data));
	}

	@RequestMapping("/save-trndtl-wastage")
	public AppResponse saveTrndtlWastage(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTrndtlWastage(dataList));
	}

	@RequestMapping("/save-prod-wastage-cause")
	public AppResponse saveProdWastageCause(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveProdWastageCause(dataList));
	}

}
