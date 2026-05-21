/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.mk.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.mk.service.Mk1002Service;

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
 * @author Md. Meher Dewan on 21 October 2025
 */

@RestController
@RequestMapping(value = { "/mk/mk1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Mk1002Controller extends BaseController {

	@Autowired
	Mk1002Service service;

	@RequestMapping("/save-mk-organization")
	public AppResponse saveOrganization(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOrganization(data));
	}
	
	@RequestMapping("/save-mk-projectsparticipator")
	public AppResponse saveProjectsparticipator(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveProjectsparticipator(data));
	}

}
