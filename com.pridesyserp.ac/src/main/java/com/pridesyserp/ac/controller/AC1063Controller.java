package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1063Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan
 */

@RestController(value = "AC1063Controller")
@RequestMapping(value = { "/ac/ac1063" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1063Controller {

	@Autowired
	AC1063Service service;

	@RequestMapping("/save-ac-bankloan-pay")
	public AppResponse saveAppset(@RequestBody Map<String, Object> listData) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAcBankloanPay(listData));
	}

}
