package com.pridesyserp.sl.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1080Service;

@RestController
@RequestMapping(value = { "/sl/sl1080" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1080Controller extends BaseController {

	@Autowired
	SL1080Service sl1080Service;

	@RequestMapping("/save-sl-in-item-group-user")
	public AppResponse saveItemGroupUser(@RequestBody List<Map<String, Object>> data) {
		return sl1080Service.saveItemGroupUser(data);
	}

}
