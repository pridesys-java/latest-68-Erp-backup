/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.service.IN1165Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "In1165Controller")
@RequestMapping(value = { "/in/in1165" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1165Controller extends BaseController {

	@Autowired
	IN1165Service service;

	@RequestMapping("/save-sales-return")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return service.save(data);
	}

	@RequestMapping("/save-item-srl")
	public AppResponse saveItemSrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
	}
}
