/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.AcBankdtl;
import com.pridesyserp.sl.jpa.entity.InItemCompPolTrancSetup;
import com.pridesyserp.sl.jpa.entity.SlBank;
import com.pridesyserp.sl.jpa.entity.SlConfig;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
import com.pridesyserp.sl.jpa.entity.SlInstpol;
import com.pridesyserp.sl.jpa.entity.SlItemprice;
import com.pridesyserp.sl.jpa.entity.SlItemrateChanges;
import com.pridesyserp.sl.jpa.entity.SlSalesType;
import com.pridesyserp.sl.jpa.entity.SlSalesrep;
import com.pridesyserp.sl.jpa.entity.SlSalestypeSalesAcc;
import com.pridesyserp.sl.service.SL1045Service;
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
 * @author LENOVO
 */
@RestController(value = "Sl1045Controller")
@RequestMapping(value = { "/sl/sl1045" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1045Controller extends BaseController {

	@Autowired
	SL1045Service service;

	@RequestMapping("/save-cust-type")
	public AppResponse saveSlCusttype(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlCusttype(data));
	}

	@RequestMapping("/save-cnfig")
	public AppResponse saveConfig(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveConfig(data));
	}

	@RequestMapping("/save-customer")
	public AppResponse saveCustomer(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomer(data));
	}

	@RequestMapping("/save-item-price")
	public AppResponse saveItemPrice(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemPrice(dataList));
	}

	@RequestMapping("/save-inst-pool")
	public AppResponse saveInstPol(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInstPol(dataList));
	}

	@RequestMapping("/save-sales-erp")
	public AppResponse saveSalesErp(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalesErp(dataList));
	}

	@RequestMapping("/save-sale-type")
	public AppResponse saveSalesType(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalesType(dataList));
	}

	@RequestMapping("/save-sales-type-sales-acc")
	public AppResponse saveSalesTypeSaleAcc(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalesTypeSaleAcc(dataList));
	}

	// on;y update
	@RequestMapping("/save-bank-dtl")
	public AppResponse saveBankDtl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBankDtl(dataList));
	}

	@RequestMapping("/save-item-com-pol-tranc-set-up")
	public AppResponse saveItemComPolTrancSetup(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemComPolTrancSetup(dataList));
	}

	@RequestMapping("/save-sl-bank")
	public AppResponse saveSlBank(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlBank(data));
	}

	@RequestMapping("/save-item-rate-chamges")
	public AppResponse saveSlItemrateChanges(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlItemrateChanges(data));
	}

	@RequestMapping("/remove-customer")
	public AppResponse delete(@RequestParam("CUSTOMER_NO") Long customerNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteCustomer(customerNo));
	}

}
