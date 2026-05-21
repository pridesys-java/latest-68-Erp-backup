/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.service.IN1216Service;
import com.pridesyserp.in.service.IN1231Service;

import java.util.HashMap;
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
 * @author LENOVO
 */
@RestController(value = "In1216Controller")
@RequestMapping(value = { "/in/in1216" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1216Controller extends BaseController {

	@Autowired
	IN1216Service service;

	@RequestMapping("/save-item-wise-pur-req-creation")
	public AppResponse saveInPurreq(@RequestBody Map<String, Object> data) {
		return service.saveInPurreq(data);
	}

}
