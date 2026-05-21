/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1004Service;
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

@RestController(value = "Hr1004Controller")
@RequestMapping(value = { "/hr/hr1004" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1004Controller extends BaseController {
	@Autowired
	HR1004Service service;

	@RequestMapping("/save-roster-policy")
	public AppResponse saveAttnExceptionMst(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDurationpol(data));
	}

	@RequestMapping("/remove-roster-policy")
	public AppResponse delete(@RequestParam("MASTER_POL_NO") Long poolNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(poolNo));
	}

}
