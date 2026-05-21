package com.pridesyserp.in.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.dto.IN1283SplitDto;
import com.pridesyserp.in.service.IN1283Service;

@RestController
@RequestMapping(value = { "in/in1283" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1283Controller extends BaseController {

	@Autowired
	IN1283Service service;

	@RequestMapping("/save-split")
	public AppResponse saveSplit(@RequestBody List<IN1283SplitDto> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSplit(data));

	}
}
