package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1304Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrOrderfab;
import com.pridesyserp.gr.jpa.entity.GrOrderfabdtl;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = { "/gr/gr1304" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1304Controller extends BaseController {

	@Autowired
	GR1304Service service;

	@RequestMapping("/gr-orderfab")
	public AppResponse grOrderfab(@RequestBody List<GrOrderfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfab(data));
	}

	@RequestMapping("/gr-orderfabdtl-list")
	public AppResponse grOrderfabdtlList(@RequestBody List<GrOrderfabdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderfabdtlList(data));
	}

	@RequestMapping("/save-gr-orderfab-master-dtl")
	public AppResponse saveGrOrderfab(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrOrderfab(data));
	}

}
