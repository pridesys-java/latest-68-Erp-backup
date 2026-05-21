/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1117Service;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 26 October 2025
 */

@RestController
@RequestMapping(value = { "/hr/hr1117" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1117Controller extends BaseController {
	private static final Logger logger = LoggerFactory.getLogger(Hr1117Controller.class);
	private final HR1117Service service;

	@PostMapping("/employee-list-params")
	public AppResponse getEmployeeListParams(@RequestParam(value = "ACTIVE_FLAG", defaultValue = "") Long activeFlag) {
		return AppResponse.build(HttpStatus.OK).body(service.getEmployeeListParams(activeFlag));
	}

}
