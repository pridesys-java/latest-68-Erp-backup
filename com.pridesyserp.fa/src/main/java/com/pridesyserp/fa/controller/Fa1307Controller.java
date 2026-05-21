package com.pridesyserp.fa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fa.jpa.entity.FaInItemCategory;
import com.pridesyserp.fa.service.Fa1307Service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/fa/fa1307" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fa1307Controller extends BaseController {

	@Autowired
	Fa1307Service service;

	@RequestMapping("/save-in-item-category")
	public AppResponse saveInItemCategory(@RequestBody FaInItemCategory data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemCategory(data));
	}

}
