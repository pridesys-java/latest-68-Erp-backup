package com.pridesyserp.kn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrQtn;
import com.pridesyserp.kn.service.KN1023Service;

@RestController
@RequestMapping(value = { "/kn/kn1023" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1023Controller {

	@Autowired
	KN1023Service service;

	@RequestMapping("/kn-qtn-single")
	public AppResponse knQtnSingle(@RequestBody GrQtn data) {
		return AppResponse.build(HttpStatus.OK).body(service.knQtnSingle(data));
	}
}
