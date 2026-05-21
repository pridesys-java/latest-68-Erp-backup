package com.pridesyserp.fs.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fs.service.Fs1001Service;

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
@RequestMapping(value = { "/fs/fs1001" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fs1001Controller extends BaseController {

	@Autowired
	Fs1001Service service;

	@RequestMapping("/save-fs-in-trn-single")
	public AppResponse saveSlInTrnSingle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.slInTrnSingle(data));
	}

	@RequestMapping("/save-sl-in-itemsrl-list")
	public AppResponse saveSlInItemsrlList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.slInItemsrlList(data));
	}

	@RequestMapping("/save-sl-collection")
	public AppResponse saveSlCollection(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlCollection(data));
	}
	
	@RequestMapping("/get-sl-sales-type")
	public AppResponse getSlSalesType() {
		return AppResponse.build(HttpStatus.OK).body(service.getSlSalesType());
	}
}
