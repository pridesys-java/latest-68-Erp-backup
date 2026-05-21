package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.KN1080Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.GrTnajob;
import com.pridesyserp.kn.jpa.entity.GrTnajobdtl;
import com.pridesyserp.kn.jpa.entity.GrTnaitemdtl;
import com.pridesyserp.kn.jpa.entity.GrTnauser;

@RestController
@RequestMapping(value = { "/kn/kn1080" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1080Controller extends BaseController {

	@Autowired
	KN1080Service service;

	@RequestMapping("/gr-tnajob-single")
	public AppResponse grTnajobSingle(@RequestBody GrTnajob data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnajobSingle(data));
	}

	@RequestMapping("/gr-tnajobdtl-single")
	public AppResponse grTnajobdtlSingle(@RequestBody GrTnajobdtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnajobdtlSingle(data));
	}

	@RequestMapping("/kn-tnaitemdtl-single")
	public AppResponse grTnaitemdtlSingle(@RequestBody GrTnaitemdtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaitemdtlSingle(data));
	}

	@RequestMapping("/gr-tnaitemdtl-list")
	public AppResponse grTnaitemdtlList(@RequestBody List<GrTnaitemdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaitemdtlList(data));
	}

	@RequestMapping("/kn-tna-user-list")
	public AppResponse grTnaUserList(@RequestBody List<GrTnauser> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaUserList(data));
	}

}
