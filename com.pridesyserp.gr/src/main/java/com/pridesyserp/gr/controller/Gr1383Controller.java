package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1383Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrSupinquiryterms;
import com.pridesyserp.gr.jpa.entity.GrSupinqtermstemplate;

@RestController
@RequestMapping(value = { "/gr/gr1383" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1383Controller extends BaseController {

	@Autowired
	GR1383Service service;

	@RequestMapping("/gr-supinquiry-terms-list")
	public AppResponse grSupinquiryTermsList(@RequestBody List<GrSupinquiryterms> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquiryTermsList(data));
	}

	@RequestMapping("/gr-supinquirytemplate-master-details-single")
	public AppResponse grSupinquirytemplateMasterDetailsSingle(@RequestBody GrSupinqtermstemplate data) {
		return AppResponse.build(HttpStatus.OK).body(service.grSupinquirytemplateMasterDetailsSingle(data));
	}

	@RequestMapping("/save-gr-supinquiry-template-list")
	public AppResponse saveGrSupinquiryTemplateList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrSupinquiryTemplateList(data));
	}

}
