/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InWoapproval;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.service.IN1043Service;

import io.swagger.annotations.ApiParam;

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
 * @author LENOVO
 */
@RestController(value = "In1043Controller")
@RequestMapping(value = { "/in/in1043" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1043Controller extends BaseController {

	@Autowired
	IN1043Service service;

	@RequestMapping("/save-work-order")
	public AppResponse saveInWorkorder(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWorkorder(data));
	}

	@RequestMapping("/save-approval")
	public AppResponse saveInWoapproval(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWoapproval(data));
	}

	@RequestMapping("/proc-approval")
	public AppResponse procApproval(@RequestBody InWorkorder data) {
		return AppResponse.build(HttpStatus.OK).body(service.procApproval(data));
	}

	@RequestMapping("/proc-update-wo-status")
	public AppResponse procUpdateWorkOrderStatus(
			@ApiParam(value = "{\"WO_NO\": 123,\"STATUS_NO\": 123,\"REMARKS\": \"remarks\"}") @RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.procUpdateWorkOrderStatus(data));
	}

}
