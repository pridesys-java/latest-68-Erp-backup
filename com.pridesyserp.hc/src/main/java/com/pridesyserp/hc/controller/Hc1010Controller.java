package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1010Service;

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
@RequestMapping(value = { "/hc/hc1010" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1010Controller extends BaseController {

	@Autowired
	Hc1010Service service;

	@RequestMapping("/get-hc-costhead-data")
	public AppResponse saveHcCostheadData() {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcCostheadData());
	}

	@RequestMapping("/save-hc-costrate")
	public AppResponse saveHcCostrate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcCostrate(data));
	}

	@RequestMapping("/save-hc-costhead-costrate-list")
	public AppResponse saveHcCostheadCostrateList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcCostheadCostrateList(data));
	}
}
