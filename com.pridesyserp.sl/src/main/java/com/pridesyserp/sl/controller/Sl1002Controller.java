/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlCustOpenBal;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCustomerBu;
import com.pridesyserp.sl.jpa.entity.SlCustomerType;
import com.pridesyserp.sl.jpa.entity.SlCusttypeDiscountPol;
import com.pridesyserp.sl.service.SL1002Service;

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
 * SL_1002 Customer Setup
 */
@RestController(value = "Sl1002Controller")
@RequestMapping(value = { "/sl/sl1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1002Controller extends BaseController {

	@Autowired
	SL1002Service service;

	@RequestMapping("/save-sl-customer")
	public AppResponse saveCustomer(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomer(data));
	}

	@RequestMapping("/save-customer-type")
	public AppResponse saveCustomerType(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomerType(data));
	}

	@RequestMapping("/save-customer-open-bal")
	public AppResponse saveCustomerOpenBal(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomerOpenBal(data));
	}

	@RequestMapping("/save-customer-bu")
	public AppResponse saveCustomerBu(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomerBu(data));
	}

	@RequestMapping("/save-customer-type-discount-pol")
	public AppResponse saveCustomerTypeDiscountPol(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomerTypeDiscountPol(data));
	}

	@RequestMapping("/remove-customer")
	public AppResponse delete(@RequestParam("CUSTOMER_NO") Long customerNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(customerNo));
	}

}
