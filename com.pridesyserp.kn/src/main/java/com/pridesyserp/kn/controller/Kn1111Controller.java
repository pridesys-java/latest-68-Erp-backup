package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.Kn1111Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.KnSmp;
import com.pridesyserp.kn.jpa.entity.KnSmpsize;
import com.pridesyserp.kn.jpa.entity.KnSmptrims;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = { "/kn/kn1111" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1111Controller extends BaseController {

	@Autowired
	Kn1111Service service;

	@RequestMapping("/gr-sample-entry-single")
	public AppResponse grSampleEntrySingle(@RequestBody KnSmp data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSampleEntrySingle(data));
	}

	@RequestMapping("/gr-smpsize-list")
	public AppResponse grSmpsizeList(@RequestBody List<KnSmpsize> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSmpsizeList(data));
	}

	@RequestMapping("/gr-smptrims-list")
	public AppResponse grSmptrimsList(@RequestBody List<KnSmptrims> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSmptrimsList(data));
	}

	// #API_SECTION#
}
