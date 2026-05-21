/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InGengatereturn;
import com.pridesyserp.in.jpa.entity.InGengatereturndtl;
import com.pridesyserp.in.service.IN1146Service;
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
 * IN_1146 Gate Pass Return
 */
@RestController(value = "In1146Controller")
@RequestMapping(value = { "/in/in1146" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1146Controller extends BaseController {

	@Autowired
	IN1146Service service;

	@RequestMapping("/save-gen-gate-return")
	public AppResponse saveLocation(@RequestBody Map<String, Object> data) {
		return service.save(data);
	}

	@RequestMapping("/save-gen-gate-return-dtl")
	public AppResponse saveGengat(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGengatereturndtl(dataList));
	}

	@RequestMapping("/remove-gen-gate-return")
	public AppResponse delete(@RequestParam("GENGATERETURN_NO") Long gatepasReturnNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteGengatePass(gatepasReturnNo));
	}

}