package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.Kn1027Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.KnProjection;

@RestController
@RequestMapping(value = { "/kn/kn1027" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1027Controller extends BaseController {

	@Autowired
	Kn1027Service service;

	@RequestMapping("/gr-projection-single")
	public AppResponse grProjectionSingle(@RequestBody KnProjection data) {
		return AppResponse.build(HttpStatus.OK).body(service.grProjectionSingle(data));
	}

	// #API_SECTION#

}
