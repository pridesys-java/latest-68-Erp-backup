package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrSupinquiry;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryacc;
import com.pridesyserp.gr.service.GR1382Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryaccdtl;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryorder;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryterms;

@RestController
@RequestMapping(value = { "/gr/gr1382" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1382Controller extends BaseController {

	@Autowired
	GR1382Service service;

	@RequestMapping("/gr-supinquiryaccdtl-single")
	public AppResponse grSupinquiryaccdtlSingle(@RequestBody GrSupinquiryaccdtl data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquiryaccdtlSingle(data));
	}

	@RequestMapping("/gr-supinquiryaccdtl-list")
	public AppResponse grSupinquiryaccdtlList(@RequestBody List<GrSupinquiryaccdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquiryaccdtlList(data));
	}

	@RequestMapping("/gr-supinquiry-sup-single")
	public AppResponse grSupinquirySupSingle(@RequestBody GrSupinquiry data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquirySupSingle(data));
	}

	@RequestMapping("/gr-supinquiry-single")
	public AppResponse grSupinquirySingle(@RequestBody GrSupinquiry data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquirySingle(data));
	}

	@RequestMapping("/gr-supinorder-list")
	public AppResponse grSupinorderList(@RequestBody List<GrSupinquiryorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinorderList(data));
	}

	@RequestMapping("/gr-supinquiracc-list")
	public AppResponse grSupinquiraccList(@RequestBody List<GrSupinquiryacc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquiraccList(data));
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
