/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.entity.GrBookingFab;
import com.pridesyserp.kn.jpa.entity.GrPreBookingfab;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.entity.GrPreBookingorder;
import com.pridesyserp.kn.service.KN1005Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@RestController
@RequestMapping(value = { "/kn/kn1005" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Kn1005Controller extends BaseController {

	@Autowired
	KN1005Service service;

	@RequestMapping("/gr-booking-single")
	public AppResponse grBookingSingle(@RequestBody KnGrBooking data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
	}

	@RequestMapping("/gr-bookingorder-list")
	public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
	}

	@RequestMapping("/gr-bookingfab-list")
	public AppResponse grBookingfabList(@RequestBody List<GrBookingFab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grBookingfabList(data));
	}

	@RequestMapping("/gr-pre-bookingorder-single")
	public AppResponse grPreBookingorderSingle(@RequestBody GrPreBookingorder data) {
		return AppResponse.build(HttpStatus.OK).body(service.grPreBookingorderSingle(data));
	}

	@RequestMapping("/gr-pre-bookingorder-list")
	public AppResponse grPreBookingorderList(@RequestBody List<GrPreBookingorder> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grPreBookingorderList(data));
	}

	@RequestMapping("/gr-pre-bookinfab-list")
	public AppResponse grPreBookinfabList(@RequestBody List<GrPreBookingfab> data) {
		return AppResponse.build(HttpStatus.OK).body(service.grPreBookinfabList(data));
	}



}
