package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1003Service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/hc/hc1003" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1003Controller extends BaseController {

	@Autowired
	Hc1003Service service;

	@RequestMapping("/save-pr-article")
	public AppResponse savePrArticle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePrArticle(data));
	}

	@RequestMapping("/save-pr-prodprocess-template")
	public AppResponse savePrProdprocesstemplate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePrProdprocesstemplate(data));
	}

}
