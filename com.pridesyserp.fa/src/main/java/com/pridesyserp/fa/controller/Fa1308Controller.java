package com.pridesyserp.fa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fa.jpa.entity.FaInPack;
import com.pridesyserp.fa.jpa.entity.FaInUom;
import com.pridesyserp.fa.service.Fa1308Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/fa/fa1308" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fa1308Controller extends BaseController {

	@Autowired
	Fa1308Service service;

	@RequestMapping("/save-in-uom-list")
	public AppResponse saveInUomList(@RequestBody List<FaInUom> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInUomList(data));
	}

	@RequestMapping("/save-in-pack-single")
	public AppResponse saveInPackSingle(@RequestBody FaInPack data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInPackSingle(data));
	}

}
