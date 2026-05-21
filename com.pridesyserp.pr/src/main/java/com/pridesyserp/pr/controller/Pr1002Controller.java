package com.pridesyserp.pr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.pr.service.PR1002Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/pr/pr1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Pr1002Controller extends BaseController {

	@Autowired
	PR1002Service service;

	@RequestMapping("/save-fab-analysis")
	public AppResponse saveFabAnalysis(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFabAnalysis(data));
	}

}
