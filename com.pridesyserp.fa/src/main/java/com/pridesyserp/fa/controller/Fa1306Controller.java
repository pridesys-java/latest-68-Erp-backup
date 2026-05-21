package com.pridesyserp.fa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fa.jpa.entity.FaInItem;
import com.pridesyserp.fa.jpa.entity.FaInItemBuAcc;
import com.pridesyserp.fa.service.Fa1306Service;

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
@RequestMapping(value = { "/fa/fa1306" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fa1306Controller extends BaseController {

	@Autowired
	Fa1306Service service;

	@RequestMapping("/save-fa-item-single")
	public AppResponse saveFaItemSingle(@RequestBody FaInItem data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFaItemSingle(data));
	}

	@RequestMapping("/save-fa-item-bu-acc")
	public AppResponse saveFaItemBuAcc(@RequestBody List<FaInItemBuAcc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFaItemBuAcc(data));
	}

}
