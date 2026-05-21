/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1124Service;
import com.pridesyserp.core.model.AppResponse;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1124Controller")
@RequestMapping(value = { "/ac/ac1124" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class AC1124Controller extends BaseController {

	public static final String SAVE_SETUP = "/save-company-wise-setup";
	private final AC1124Service service;

	@RequestMapping(SAVE_SETUP)
	public AppResponse saveSetup(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSetup(data));
	}

}
