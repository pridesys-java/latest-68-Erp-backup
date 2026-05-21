package com.pridesyserp.hr.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrOtAdjustment;
import com.pridesyserp.hr.service.HR1087Service;

@RestController("Hr1087Controller")
@RequestMapping(value = { "/hr/hr1087" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1087Controller {

	@Autowired
	HR1087Service hr1087Service;

	@RequestMapping("/save-ot-adujustment-list")
	public AppResponse saveOtAdjustment(@RequestBody List<HrOtAdjustment> data) {
		return AppResponse.build(HttpStatus.OK).body(hr1087Service.saveOtAdjustment(data));
	}

}
