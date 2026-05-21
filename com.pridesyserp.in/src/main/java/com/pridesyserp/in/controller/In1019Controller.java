package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InSuppoffer;
import com.pridesyserp.in.service.IN1019Service;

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
 * @author Md. Meher Dewan
 */

@RestController(value = "In1019Controller")
@RequestMapping(value = { "/in/in1019" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1019Controller extends BaseController {

	@Autowired
	IN1019Service service;

	@RequestMapping("/save-in-supplier-offier")
	public AppResponse saveInSupplierOffier(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInSupplierOffier(data));
	}
	
	@RequestMapping("/save-in-piterm")
	public AppResponse saveInPiterm(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPiterm(data));
	}
	
	@RequestMapping("/save-in-piterm-template")
	public AppResponse saveInPitermTemplate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPitermTemplate(data));
	}
	
	@RequestMapping("/save-in-piterm-setup")
	public AppResponse saveInPitermSetup(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPitermSetup(data));
	}
	


}
