/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlIndOthercondition;
import com.pridesyserp.sl.service.SL1038Service;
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

@RestController(value = "Sl1038Controller")
@RequestMapping(value = { "/sl/sl1038" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1038Controller extends BaseController {

	@Autowired
	SL1038Service service;

	@RequestMapping("/save-sl-ind-contract")
	public AppResponse saveSlIndContract(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndContract(data));
	}
	
	@RequestMapping("/save-sl-doctype")
	public AppResponse saveSlDoctype(@RequestBody List<Map<String, Object>>  data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlDocType(data));
	}
	
	@RequestMapping("/save-sl-ind-other-condition")
	public AppResponse saveSlIndOthercondition(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndOthercondition(data));
	}

}
