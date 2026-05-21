package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrProjectionfab;
import com.pridesyserp.kn.service.KN1028Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/kn/kn1028" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1028Controller extends BaseController {

	@Autowired
	KN1028Service service;

	@RequestMapping("/gr-projectionfab-list")
	public AppResponse grProjectionfabList(@RequestBody List<GrProjectionfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grProjectionfabList(data));
	}

}
