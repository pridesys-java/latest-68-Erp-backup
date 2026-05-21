package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1353Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitysubgroup;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitygroup;
import com.pridesyserp.gr.jpa.entity.GrTnaactivity;
import com.pridesyserp.gr.jpa.entity.GrTnaMailsetup;
import com.pridesyserp.gr.jpa.entity.GrTnausergroup;

@RestController
@RequestMapping(value = { "/gr/gr1353" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1353Controller extends BaseController {

	@Autowired
	GR1353Service service;

	@RequestMapping("/gr-tnaactivity-single")
	public AppResponse grTnaactivitySingle(@RequestBody GrTnaactivity data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitySingle(data));
	}

	@RequestMapping("/gr-tnaactivitygroup-single")
	public AppResponse grTnaactivitygroupSingle(@RequestBody GrTnaactivitygroup data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitygroupSingle(data));
	}

	@RequestMapping("/gr-tnaactivitysubgroup-list")
	public AppResponse grTnaactivitysubgroupList(@RequestBody List<GrTnaactivitysubgroup> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitysubgroupList(data));
	}

	@RequestMapping("/gr-tna-mailsetup-single")
	public AppResponse grTnaMailsetupSingle(@RequestBody GrTnaMailsetup data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnaMailsetupSingle(data));
	}

	@RequestMapping("/save-gr-tna-mailsetup-list")
	public AppResponse saveGrTnaMailsetupList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrTnaMailsetupList(data));
	}

	@RequestMapping("/gr-tnausergroup-single")
	public AppResponse grTnausergroupSingle(@RequestBody GrTnausergroup data) {
		return AppResponse.build(HttpStatus.OK).body(service.grTnausergroupSingle(data));
	}

	@RequestMapping("/save-gr-tnausergroup")
	public AppResponse saveGrTnaUserGroup(@RequestBody Map<String, Object> request) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrTnaUserGroup(request));
	}
}
