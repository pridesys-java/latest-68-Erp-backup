/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.bi.controller;

import com.pridesyserp.bi.service.BI1004Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@RestController
@RequestMapping(value = { "/bi/bi1004" }, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class BI1004Controller extends BaseController {

	@Autowired
	BI1004Service service;

	@PostMapping("/save-bi-user-grant-obj")
	public AppResponse saveBiUserGrantobj(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBiUserGrantobj(data));
	}
	
	@RequestMapping("/source-list-privilege")
	public AppResponse getSourcInfoPrivilege(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.getSourcInfoPrivilege(data));
	}
	
	@RequestMapping("/template-list-by-source")
	public AppResponse getTemplateListBySourceId(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.getTemplateListBySourceId(data));
	}
	
	@RequestMapping("/source-object-remove")
	public AppResponse removeSourceById(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.removeSourceById(data));
	}

}
