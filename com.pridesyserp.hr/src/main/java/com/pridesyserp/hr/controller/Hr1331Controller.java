/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.app.AppConstants;
import com.pridesyserp.hr.service.HR1331Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

/**
 * Final Settlement Statement
 */

@RestController(value = "Hr1331Controller")
@RequestMapping(value = { "/hr/hr1331" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1331Controller extends BaseController {

	@Autowired
	HR1331Service service;

	@RequestMapping("/save-final-settlement")
	public AppResponse saveFinalSettlement(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).message(AppConstants.SUCCESS).body(service.saveFsTran(data));
	}

	@RequestMapping("/save-bill-payment")
	public AppResponse saveBillPayment(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).message(AppConstants.SUCCESS).body(service.saveBillPayment(data));
	}

}
