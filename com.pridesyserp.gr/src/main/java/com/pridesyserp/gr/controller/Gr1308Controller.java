package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1308Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.gr.jpa.entity.GrAccColorsizeCode;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.entity.GrOrderacccolor;
import com.pridesyserp.gr.jpa.entity.GrOrderaccpo;
import com.pridesyserp.gr.jpa.entity.GrOrderaccsizedtl;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = { "/gr/gr1308" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1308Controller extends BaseController {

	@Autowired
	GR1308Service service;

	@RequestMapping("/gr-orderacc-list")
	public AppResponse grOrderaccList(@RequestBody List<GrOrderacc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderaccList(data));
	}

	@RequestMapping("/gr-orderacc-sizedtl-list")
	public AppResponse grOrderaccSizedtlList(@RequestBody List<GrOrderaccsizedtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderaccSizedtlList(data));
	}

	@RequestMapping("/gr-acc-colorsize-code-list")
	public AppResponse grAccColorsizeCodeList(@RequestBody List<GrAccColorsizeCode> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grAccColorsizeCodeList(data));
	}

	@RequestMapping("/gr-orderacccolor-list")
	public AppResponse grOrderacccolorList(@RequestBody List<GrOrderacccolor> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderacccolorList(data));
	}

	@RequestMapping("/gr-orderaccpo-list")
	public AppResponse grOrderaccpoList(@RequestBody List<GrOrderaccpo> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderaccpoList(data));
	}

	@RequestMapping("/gr-acc-countrywise-code-list")
	public AppResponse saveGrAccCountryWiseCode(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrAccCountryWiseCode(data));
	}
}
