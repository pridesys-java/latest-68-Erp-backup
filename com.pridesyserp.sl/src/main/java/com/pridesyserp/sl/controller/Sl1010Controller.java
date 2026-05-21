/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1010Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 22 July 2025
 */
@RestController
@RequestMapping(value = { "/sl/sl1010" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1010Controller extends BaseController {

	@Autowired
	SL1010Service service;

	@RequestMapping("/save-sales-period")
	public AppResponse saveSalesPeriod(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalesPeriod(data));
	}

}
