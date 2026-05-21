/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWoterm;
import com.pridesyserp.in.jpa.entity.InWotermSetup;
import com.pridesyserp.in.jpa.entity.InWotermTemplate;
import com.pridesyserp.in.service.IN1160Service;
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
 * @author LENOVO
 */
@RestController(value = "In1160Controller")
@RequestMapping(value = { "/in/in1160" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1160Controller extends BaseController {

	@Autowired
	IN1160Service service;

	@RequestMapping("/save-work-order")
	public AppResponse saveInWorkorder(@RequestBody Map<String, Object> data) {
		return service.saveInWorkorder(data);
	}

	@RequestMapping("/remove-wo")
	public AppResponse deleteWorkOrder(@RequestParam("WO_NO") Long woNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteWorkOrder(woNo));
	}

	@RequestMapping("/save-wo-term-template")
	public AppResponse saveInWotermTemplate(@RequestBody Map<String, Object> data) {
		return service.saveInWotermTemplate(data);
	}

	@RequestMapping("/save-wo-term-set-up")
	public AppResponse saveInWotermSetup(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWotermSetup(dataList));
	}

	@RequestMapping("/save-wo-term")
	public AppResponse saveInWoterm(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInWoterm(dataList));
	}

	@RequestMapping("/remove-wo-term-template")
	public AppResponse deleteWoTermTemplate(@RequestParam("TEMPLATE_NO") Long templateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteWoTermTemplate(templateNo));
	}

	@RequestMapping("/remove-wo-term")
	public AppResponse deleteWoTerm(@RequestParam("WO_NO") Long woNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteByWo(woNo));
	}

}
