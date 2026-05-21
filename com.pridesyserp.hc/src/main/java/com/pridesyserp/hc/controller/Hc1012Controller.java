package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1012Service;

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
@RequestMapping(value = { "/hc/hc1012" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1012Controller extends BaseController {

	@Autowired
	Hc1012Service service;

	@RequestMapping("/save-hc-sample-tracking-entry")
	public AppResponse saveHcSampleTrackingEntry(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcSampleTrackingEntry(data));
	}
	
	@RequestMapping("/save-hc-sampletrac-action-list")
	public AppResponse saveHcSampleTrackActionList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHcSampleTrackActionList(data));
	}
}
