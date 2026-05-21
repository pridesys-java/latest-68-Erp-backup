package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1315Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrPi;
import com.pridesyserp.gr.jpa.entity.GrPidtl;

@RestController
@RequestMapping(value = { "/gr/gr1315" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1315Controller extends BaseController {

	@Autowired
	GR1315Service service;

	@RequestMapping("/gr-pi-single")
	public AppResponse grPiSingle(@RequestBody GrPi data) {
		return AppResponse.build(HttpStatus.OK).body(service.grPiSingle(data));
	}

	@RequestMapping("/gr-pidtl-list")
	public AppResponse grPidtlList(@RequestBody List<GrPidtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grPidtlList(data));
	}

	// #API_SECTION#

}
