package com.pridesyserp.kn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrQtnfab;
import com.pridesyserp.kn.service.KN1025Service;

@RestController
@RequestMapping(value = { "/kn/kn1025" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1025Controller extends BaseController {
	@Autowired
	KN1025Service service;

	@RequestMapping("/gr-qtnfab-list")
	public AppResponse grQtnfabList(@RequestBody List<GrQtnfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.knQtnfabList(data));
	}
}
