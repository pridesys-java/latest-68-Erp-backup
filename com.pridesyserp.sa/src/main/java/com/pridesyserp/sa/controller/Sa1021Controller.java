/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.service.SA1021Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1021Controller")
@RequestMapping(value = { "/sa/sa1021" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sa1021Controller extends BaseController {

	@Autowired
	SA1021Service service;

	@RequestMapping("/save-sabusinessarea")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSaBusinessArea(data));
	}

	@RequestMapping("/remove-sabusinessarea")
	public AppResponse delete(@RequestParam("BA_NO") Long id) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(id));
	}

}
