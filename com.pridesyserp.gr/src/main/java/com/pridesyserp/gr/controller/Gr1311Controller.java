package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1311Service;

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
import com.pridesyserp.gr.jpa.entity.GrBookingacc;
import com.pridesyserp.gr.jpa.entity.GrBookingorder;
import com.pridesyserp.gr.jpa.entity.GrBookingaccdtl;

@RestController
@RequestMapping(value = { "/gr/gr1311" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1311Controller extends BaseController {

	@Autowired
	GR1311Service service;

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

	@RequestMapping("/gr-bookingaccdtl-list")
	public AppResponse grOrderaccdtlList(@RequestBody List<GrBookingaccdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grOrderaccdtlList(data));
	}

	@RequestMapping("/gr-bookingacc-list")
	public AppResponse grBookingaccList(@RequestBody List<GrBookingacc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingaccList(data));
	}

	@RequestMapping("/save-gr-utilization-plan-list")
	public AppResponse saveGrUtilizationPlanList(@RequestBody List<Map<String, Object>> request) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrUtilizationPlanList(request));
	}
	
	@RequestMapping("/save-gr-booking-order")
	public AppResponse saveGrBookingOrder(@RequestBody Map<String, Object> request) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrBookingOrder(request));
	}

}
