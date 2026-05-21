package com.pridesyserp.sl.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlDelSchedule;
import com.pridesyserp.sl.service.SL1108Service;

@RestController(value = "Sl1108Controller")
@RequestMapping(value = { "/sl/sl1108" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1108Controller extends BaseController {
	@Autowired
	SL1108Service service;

	@RequestMapping("/save-del-schedule")
	public AppResponse saveDelSchedule(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSchedule(data));
	}
	
	@RequestMapping("/update-bill-send")
	public AppResponse updateBillSend(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.updateBillSend(data));
	}
	
	@RequestMapping("/update-bill-rcv")
	public AppResponse updateBillRcv(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.updateBillRcv(data));
	}

}
