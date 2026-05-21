package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.service.GR1510Service;

@RestController
@RequestMapping(value = { "/gr/gr1510" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1510Controller extends BaseController {

	@Autowired
	GR1510Service service;

	@RequestMapping("/save-gr-bulletin-template")
	public AppResponse saveGrBulletinTemplate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrBulletinTemplate(data));
	}

}
