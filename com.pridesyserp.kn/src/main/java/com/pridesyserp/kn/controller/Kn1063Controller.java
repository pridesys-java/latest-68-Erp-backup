package com.pridesyserp.kn.controller;

/**
* @author Md. Meher Dewan on 05 October 2025
*/

import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrCmCosting;
import com.pridesyserp.kn.jpa.entity.KnAccdefloc;
import com.pridesyserp.kn.service.KN1061Service;
import com.pridesyserp.kn.service.KN1063Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@RequestMapping(value = { "/kn/kn1063" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1063Controller {
	@Autowired
	KN1063Service service;

	@RequestMapping("/gr-cm-costing-list")
	public AppResponse knCmCostingList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grCmCostingList(data));
	}
}
