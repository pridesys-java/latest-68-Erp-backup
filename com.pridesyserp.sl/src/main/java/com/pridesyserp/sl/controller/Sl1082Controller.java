package com.pridesyserp.sl.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1082Service;

@RestController(value = "Sl1082Controller")
@RequestMapping(value = { "/sl/sl1082" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1082Controller extends BaseController {

	@Autowired
	SL1082Service service;
	
	@RequestMapping("/save-sl-service")
	public AppResponse saveSlService(@RequestBody Map<String, Object> data) {
		return service.saveSlService(data);
	}

}
