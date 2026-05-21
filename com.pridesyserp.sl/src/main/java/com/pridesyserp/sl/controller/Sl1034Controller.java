/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1034Service;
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

@RestController(value = "Sl1034Controller")
@RequestMapping(value = { "/sl/sl1034" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1034Controller extends BaseController {

	@Autowired
	SL1034Service service;

	@RequestMapping("/save-sl-ind-requisition")
	public AppResponse saveSlIndRequisition(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndRequisition(data));
	}
	
	@RequestMapping("/save-sl-ind-req-condition")
	public AppResponse saveSlIndRequisitionCondition(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndRequisitionCondition(data));
	}

	@RequestMapping("/save-sl-ind-condition")
	public AppResponse saveSlIndCondition(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndCondition(data));
	}

}
