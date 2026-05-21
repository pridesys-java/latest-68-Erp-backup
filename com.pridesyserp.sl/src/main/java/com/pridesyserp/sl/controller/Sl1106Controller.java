/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlCustomerPrice;
import com.pridesyserp.sl.service.SL1106Service;
import java.util.List;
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
 * @author Md. Meher Dewan
 */

@RestController(value = "Sl1106Controller")
@RequestMapping(value = { "/sl/sl1106" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1106Controller extends BaseController {

	@Autowired
	SL1106Service service;

	@RequestMapping("/save-cutomer-price")
	public AppResponse saveCustomerPrice(@RequestBody List<Map<String, Object>>  data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCustomerPrice(data));
	}


}
