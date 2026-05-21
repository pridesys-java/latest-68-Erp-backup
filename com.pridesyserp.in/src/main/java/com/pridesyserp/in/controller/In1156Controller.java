/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemTargetRatio;
import com.pridesyserp.in.service.IN1156Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * IN_1156 Item Target Policy
 */
@RestController(value = "In1156Controller")
@RequestMapping(value = { "/in/in1156" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1156Controller extends BaseController {

	@Autowired
	IN1156Service service;

	@RequestMapping("/save-item-target-ratio")
	public AppResponse saveLocation(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

}