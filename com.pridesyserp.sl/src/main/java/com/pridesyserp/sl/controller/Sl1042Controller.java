package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlInItemsrl;
import com.pridesyserp.sl.jpa.entity.SlInTrn;
import com.pridesyserp.sl.jpa.entity.SlInTrndtl;
import com.pridesyserp.sl.service.Sl1042Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sl1042Controller")
@RequestMapping(value = { "/sl/sl1042" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1042Controller extends BaseController {

	@Autowired
	Sl1042Service service;

	@RequestMapping("/save-sl-in-trn-single")
	public AppResponse saveSlInTrnSingle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.slInTrnSingle(data));
	}

	@RequestMapping("/save-sl-in-itemsrl-list")
	public AppResponse saveSlInItemsrlList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.slInItemsrlList(data));
	}

	@RequestMapping("/save-sl-collection")
	public AppResponse saveSlCollection(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlCollection(data));
	}
}
