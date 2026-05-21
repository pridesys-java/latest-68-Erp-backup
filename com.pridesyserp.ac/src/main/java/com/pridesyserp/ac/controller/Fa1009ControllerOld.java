package com.pridesyserp.ac.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.ac.jpa.entity.FaInItemsrl;
import com.pridesyserp.ac.jpa.entity.FaInTrn;
import com.pridesyserp.ac.service.FA1009Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "FA1009Controller")
@RequestMapping(value = { "/ac/fa1009" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fa1009ControllerOld extends BaseController {

	@Autowired
	FA1009Service service;

	@RequestMapping("/in-trn-single")
	public AppResponse inTrnSingle(@RequestBody FaInTrn data) {
		return AppResponse.build(HttpStatus.OK).body(service.inTrnSingle(data));
	}

	@RequestMapping("/in-itemsrl-list")
	public AppResponse inItemsrlList(@RequestBody List<FaInItemsrl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.inItemsrlList(data));
	}

}
