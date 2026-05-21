
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.service.SA1010Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1010Controller")
@RequestMapping(value = { "/sa/sa1010" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sa1010Controller extends BaseController {
	@Autowired
	SA1010Service service;

	@RequestMapping("/save-salookup")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSaLookup(data));
	}

	@RequestMapping("/remove-salookup")
	public AppResponse delete(@RequestParam("LOOKUP_NO") Long lookupNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(lookupNo));
	}

}
