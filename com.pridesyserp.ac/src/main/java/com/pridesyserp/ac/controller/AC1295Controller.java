
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1295Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Ac1295Controller")
@RequestMapping(value = { "/ac/ac1295" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1295Controller extends BaseController {

	@Autowired
	AC1295Service service;

	@RequestMapping("/save-ac-eftschedule")
	public AppResponse save(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEftschedule(data));
	}

}
