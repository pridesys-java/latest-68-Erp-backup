package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1381Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryfab;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryterms;

@RestController
@RequestMapping(value = { "/gr/gr1381" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1381Controller extends BaseController {

	@Autowired
	GR1381Service service;

	@RequestMapping("/gr-supinquiry-single")
	public AppResponse grSupinquirySingle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquirySingle(data));
	}

	@RequestMapping("/gr-supp-order-list")
	public AppResponse grSuppOrderList(@RequestBody List<GrSupinquiryorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSuppOrderList(data));
	}

	@RequestMapping("/gr-supinquiry-fab-list")
	public AppResponse grSupinquiryFabList(@RequestBody List<GrSupinquiryfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquiryFabList(data));
	}

	@RequestMapping("/save-gr-supinquiry")
	public AppResponse saveGrSupinquiry(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrSupinquiry(data));
	}

	@RequestMapping("/save-gr-supinquiry-terms-list")
	public AppResponse saveGrSupinquiryTermsList(@RequestBody List<GrSupinquiryterms> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrSupinquiryTermsList(data));
	}

	@RequestMapping("/save-gr-supinquiry-template-list")
	public AppResponse saveGrSupinquiryTemplateList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrSupinquiryTemplateList(data));
	}

}
