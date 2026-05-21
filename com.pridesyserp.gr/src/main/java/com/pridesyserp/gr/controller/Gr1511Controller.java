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
import com.pridesyserp.gr.service.GR1511Service;

@RestController
@RequestMapping(value = { "/gr/gr1511" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1511Controller extends BaseController {

	@Autowired
	GR1511Service service;

	@RequestMapping("/save-gr-bulletin")
	public AppResponse saveGrBulletin(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrBulletin(data));
	}

}
