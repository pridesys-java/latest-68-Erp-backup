package com.pridesyserp.sl.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1084Service;

@RestController(value = "Sl1084Controller")
@RequestMapping(value = { "/sl/sl1084" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1084Controller extends BaseController {

	@Autowired
	SL1084Service service;
	
	@RequestMapping("/save-item-rate-changes")
	public AppResponse saveSlItemrateChanges(@RequestBody Map<String, Object> data) {
		return service.saveSlItemrateChanges(data);
	}

}
