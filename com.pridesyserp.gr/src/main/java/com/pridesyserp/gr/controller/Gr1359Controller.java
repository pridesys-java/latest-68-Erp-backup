package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1359Service;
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
import com.pridesyserp.gr.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.gr.jpa.entity.GrBookingorder;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = { "/gr/gr1359" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1359Controller extends BaseController {

	@Autowired
	GR1359Service service;

	@RequestMapping("/gr-booking-single")
	public AppResponse grBookingSingle(@RequestBody GrBooking data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
	}

	@RequestMapping("/save-gr-booking")
	public AppResponse saveGrBooking(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrBooking(data));
	}

	@RequestMapping("/gr-bookingacc-list")
	public AppResponse grBookingaccList(@RequestBody List<GrBookingacc> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingaccList(data));
	}

	@RequestMapping("/gr-bookingaccdtl-list")
	public AppResponse grBookingaccdtlList(@RequestBody List<GrBookingaccdtl> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingaccdtlList(data));
	}

	@RequestMapping("/gr-bookingorder-list")
	public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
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
