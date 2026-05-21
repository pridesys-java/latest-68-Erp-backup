/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.SlDeliveryChallan;
import com.pridesyserp.in.jpa.entity.SlDeliveryRoll;
import com.pridesyserp.in.service.IN1186Service;
import com.pridesyserp.in.service.IN1187Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * IN_1186 Commission Return
 */
@RestController(value = "In1187Controller")
@RequestMapping(value = { "/in/in1187" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1187Controller extends BaseController {

	@Autowired
	IN1187Service service;

	@RequestMapping("/save-commission-delivery-chalan")
	public AppResponse saveCommissionDeliveryChallan(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCommissionDeliveryChallan(data));
	}

	

}
