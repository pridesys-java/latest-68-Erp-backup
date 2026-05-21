
package com.pridesyserp.in.controller;

import com.pridesyserp.in.service.IN1293Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurAppTemplate;
import com.pridesyserp.in.jpa.entity.InPurAppTemplateDtl;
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
 * @author Java IN_1293 Reconciliation (Add)
 */
@RestController(value = "In1293Controller")
@RequestMapping(value = { "/in/in1293" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1293Controller extends BaseController {

	@Autowired
	IN1293Service service;

	/*
	 * @RequestMapping("/save-purapptemplate") public AppResponse save(@RequestBody
	 * InPurAppTemplate data) { return
	 * AppResponse.build(HttpStatus.OK).body(service.save(data)); }
	 */

	@RequestMapping("/save-purapptemplate-list")
	public AppResponse saveMasterList(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveMasterList(dataList));
	}

	@RequestMapping("/save-purapptemplate-dtl-list")
	public AppResponse saveDtlList(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlList(dataList));
	}
}
