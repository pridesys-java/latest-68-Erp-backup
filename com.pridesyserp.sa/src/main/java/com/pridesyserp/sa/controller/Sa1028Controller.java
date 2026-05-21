/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.service.SA1028Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Sa1028Controller")
@RequestMapping(value = { "/sa/sa1028" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sa1028Controller extends BaseController {

	@Autowired
	SA1028Service service;

	@RequestMapping("/save-emp-internal")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/remove-emp-internal")
	public AppResponse delete(@RequestParam("INT_EMP_NO") Long intEmpNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(intEmpNo));
	}

}
