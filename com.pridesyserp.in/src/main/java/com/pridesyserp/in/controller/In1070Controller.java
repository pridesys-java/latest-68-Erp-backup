/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.service.IN1070Service;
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
 * Internal RCV MC(IN_1070)
 */
@RestController(value = "In1070Controller")
@RequestMapping(value = { "/in/in1070" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1070Controller extends BaseController {

	@Autowired
	IN1070Service service;

	@RequestMapping("/save-internal-receive")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/save-item-srl")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSrl(dataList));
	}

	@RequestMapping("/save-location")
	public AppResponse saveLocation(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLocation(dataList));
	}

	@RequestMapping("/remove-internal-receive")
	public AppResponse delete(@RequestBody @RequestParam("TRN_NO") Long trnNo) {
		return service.deleteInternalReceive(trnNo);
	}

}
