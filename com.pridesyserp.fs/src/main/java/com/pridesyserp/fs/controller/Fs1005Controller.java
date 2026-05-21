package com.pridesyserp.fs.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fs.service.Fs1005Service;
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
@RequestMapping(value = { "/fs/fs1005" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fs1005Controller extends BaseController {

	@Autowired
	Fs1005Service service;

	@RequestMapping("/save-sl-fs-customer-type")
	public AppResponse saveSlFsCustomerType(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlFsCustomerType(data));
	}
}
