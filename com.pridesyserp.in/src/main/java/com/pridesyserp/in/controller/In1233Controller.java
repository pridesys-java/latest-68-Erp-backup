/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1233Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 18 September 2025
 */

@RestController(value = "In1233Controller")
@RequestMapping(value = { "/in/in1233" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1233Controller extends BaseController {

	@Autowired
	IN1233Service service;

	@RequestMapping("/save-receive-from-outside")
	public AppResponse saveReceiveFromOutside(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReceiveFromOutside(data));
	}

}
