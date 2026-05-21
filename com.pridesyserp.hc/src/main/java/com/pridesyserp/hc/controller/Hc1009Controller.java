package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1009Service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/hc/hc1009" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1009Controller extends BaseController {

	@Autowired
	Hc1009Service service;

	@RequestMapping("/save-hc-product-setup")
	public AppResponse saveHcProductSetup(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcProductSetup(data));
	}
	
	@RequestMapping("/save-hc-setup-process")
	public AppResponse saveHcSetupProcess(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcSetupProcess(data));
	}
	
	@RequestMapping("/save-hc-prod-technique")
	public AppResponse saveHcProdTechnique(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcProdTechnique(data));
	}
	
	@RequestMapping("/save-hc-backcoating")
	public AppResponse saveHcbackcoating(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcbackcoating(data));
	}
}
