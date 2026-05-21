/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1204Service;

import java.io.IOException;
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
 * @author Md. Meher Dewan on 7th August 2025
 */

@RestController(value = "In1204Controller")
@RequestMapping(value = { "/in/in1204" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1204Controller extends BaseController {

	@Autowired
	IN1204Service service;

	@RequestMapping("/save-compative-statement")
	public AppResponse saveCompativeStatement(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCompativeStatement(data));
	}
	
	@RequestMapping("/get-csdtl-list")
	public AppResponse getCsdtlList(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.getCsdtlList(data));
	}

	@RequestMapping("/save-cs-additional-charge")
	public AppResponse saveCsAdditionalCharge(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCsAdditionalCharge(data));
	}

	@RequestMapping("/save-cs-supplier-terms")
	public AppResponse saveCsSupplierTerms(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCsSupplierTerms(data));
	}

}
