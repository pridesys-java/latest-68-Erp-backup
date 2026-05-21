/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.service.IN1090Service;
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

/*
 * IN_1090 Internal Requisition (Mahmud)
 */

@RestController(value = "In1090Controller")
@RequestMapping(value = { "/in/in1090" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1090Controller extends BaseController {

	@Autowired
	IN1090Service service;

	@RequestMapping("/save-internal-req")
	public AppResponse saveReq(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReq(data));
	}

	@RequestMapping("/pro-created")
	public AppResponse procCreated(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procCreated(data));
	}

	@RequestMapping("/pro-settlement")
	public AppResponse procSettlement(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.procSettlement(data));
	}

	@RequestMapping("/save-approved")
	public AppResponse saveApproved(@RequestBody InReq data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveApproved(data));
	}

	@RequestMapping("/remove-req")
	public AppResponse delete(@RequestParam("REQ_NO") Long locNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(locNo));
	}

	@RequestMapping("/save-req-dtl-srl")
	public AppResponse saveDtlSrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDtlSrl(dataList));
	}

}
