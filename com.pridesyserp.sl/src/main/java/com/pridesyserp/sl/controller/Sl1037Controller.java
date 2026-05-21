/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlIndIndent;
import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import com.pridesyserp.sl.service.SL1037Service;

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

@RestController(value = "Sl1037Controller")
@RequestMapping(value = { "/sl/sl1037" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1037Controller extends BaseController {

	@Autowired
	SL1037Service service;

	@RequestMapping("/save-sl-indent")
	public AppResponse saveSlIndent(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndent(data));
	}

	@RequestMapping("/save-sl-ind-term")
	public AppResponse saveSlpiTerm(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlpiTerm(dataList));
	}

	@RequestMapping("/save-sl-ind-term-set-up")
	public AppResponse saveSlIndTermSetup(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTermSetup(dataList));
	}
	
	@RequestMapping("/save-sl-ind-term-template")
	public AppResponse saveSlIndTermTemplate(@RequestBody Map<String, Object> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndTermTemplate(dataList));
	}
}
