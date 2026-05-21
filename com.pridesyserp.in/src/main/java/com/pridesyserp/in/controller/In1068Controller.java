package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InLcCost;
import com.pridesyserp.in.service.IN1068Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Meher Dewan
 */

@RestController(value = "In1068Controller")
@RequestMapping(value = { "/in/in1068" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1068Controller extends BaseController {

	@Autowired
	IN1068Service service;

	@RequestMapping("/save-lc-cost")
	public AppResponse saveInTrnAndTrnDtl(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTrnIsuAndTrnReceive(data));
	}

}
