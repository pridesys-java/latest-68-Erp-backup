package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1357Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrBooking;

@RestController
@RequestMapping(value = { "/gr/gr1357" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1357Controller extends BaseController {

	@Autowired
	GR1357Service service;

	@RequestMapping("/gr-booking-single")
	public AppResponse grBookingSingle(@RequestBody GrBooking data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
	}
}
