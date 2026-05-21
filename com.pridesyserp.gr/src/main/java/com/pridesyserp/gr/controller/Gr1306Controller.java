package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1306Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrBooking;
import com.pridesyserp.gr.jpa.entity.GrBookingfab;
import com.pridesyserp.gr.jpa.entity.GrBookingfabdtl;
import com.pridesyserp.gr.jpa.entity.GrBookingorder;

@RestController
@RequestMapping(value = { "/gr/gr1306" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1306Controller extends BaseController {

	@Autowired
	GR1306Service service;

	@RequestMapping("/gr-booking-single")
	public AppResponse grBookingSingle(@RequestBody GrBooking data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
	}

	@RequestMapping("/save-gr-booking")
	public AppResponse saveGrBooking(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrBooking(data));
	}

	@RequestMapping("/gr-bookingorder-list")
	public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
	}

	@RequestMapping("/gr-bookingfab-list")
	public AppResponse grBookingfabList(@RequestBody List<GrBookingfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingfabList(data));
	}

	@RequestMapping("/gr-bookingfabdtl-list")
	public AppResponse grBookingfabdtlList(@RequestBody List<GrBookingfabdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingfabdtlList(data));
	}

	@RequestMapping("/save-gr-utilization-plan-list")
	public AppResponse saveGrUtilizationPlanList(@RequestBody List<Map<String, Object>> request) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrUtilizationPlanList(request));
	}

}
