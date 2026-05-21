package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1001Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/hc/hc1001" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1001Controller extends BaseController {

	@Autowired
	Hc1001Service service;

	@RequestMapping("/save-pr-product-type")
	public AppResponse savePrProductType(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePrProductType(data));
	}
}
