package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1457Service;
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
@RequestMapping(value = { "/gr/gr1457" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1457Controller extends BaseController {

	@Autowired
	GR1457Service service;

	@RequestMapping("/gr-inquiry-single")
	public AppResponse grInquirySingle(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grInquirySingle(data));
	}

	@RequestMapping("/gr-inquiryreminduser-list")
	public AppResponse grInquiryreminduserList(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grInquiryreminduserList(data));
	}
	
	@RequestMapping("/save-gr-inquiryreminduser")
	public AppResponse grinquiRyremindUser(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grinquiRyremindUser(data));
	}

}
