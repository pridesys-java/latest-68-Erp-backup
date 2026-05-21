/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InSuppOpenBal;
import com.pridesyserp.in.jpa.entity.InSupplier;
import com.pridesyserp.in.service.IN1013Service;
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
 * IN_1013 Supplier Setup
 */
@RestController(value = "In1013Controller")
@RequestMapping(value = { "/in/in1013" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1013Controller extends BaseController {

	@Autowired
	IN1013Service service;

	@RequestMapping("/save-supplier")
	public AppResponse saveSupplier(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSupplier(data));
	}

	@RequestMapping("/save-supplier-open-balance")
	public AppResponse saveLcCostDist(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOpenBalance(dataList));
	}

	@RequestMapping("/remove-supplier")
	public AppResponse delete(@RequestParam("SUPPLIER_NO") Long supplierNo,
			@RequestParam(name = "ACC_NO", required = false) Long accNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(supplierNo, accNo));
	}

	@RequestMapping("/save-supplier-accounts")
	public AppResponse saveSupplierAccount(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSupplierAccount(data));
	}

	@RequestMapping("/save-supplier-terms-list")
	public AppResponse saveSupplierTerms(@RequestBody List<Map<String, Object>> listData) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSupplierTerms(listData));
	}
}
