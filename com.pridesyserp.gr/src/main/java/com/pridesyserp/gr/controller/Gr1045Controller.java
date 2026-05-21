package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1045Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.SlNegotiationMlc;

@RestController
@RequestMapping(value = { "/gr/gr1045" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1045Controller extends BaseController {

	@Autowired
	GR1045Service service;

	@RequestMapping("/save-sl-negotiation-mlc")
	public AppResponse grCommPodtlSingle(@RequestBody SlNegotiationMlc requestData) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlNegotiationMlc(requestData));
	}

}
