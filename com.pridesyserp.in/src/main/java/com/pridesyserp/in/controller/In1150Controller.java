/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.SlDeliveryChallan;
import com.pridesyserp.in.jpa.entity.SlDeliveryRoll;
import com.pridesyserp.in.service.IN1150Service;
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
 * Commission Delivery Challan(Fab)(IN_1150)
 */
@RestController(value = "In1150Controller")
@RequestMapping(value = { "/in/in1150" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1150Controller extends BaseController {

	@Autowired
	IN1150Service service;

	@RequestMapping("/save-delivery-chalan")
	public AppResponse save(@RequestBody Map<String, Object> data) {
		return service.save(data);
	}

	@RequestMapping("/remove-delivaery-chalan")
	public AppResponse deleteChalan(@RequestParam("CHALAN_NO") Long chalanNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteChalan(chalanNo));
	}

	@RequestMapping("/remove-delivaery-chalan-dtl")
	public AppResponse deleteChalanDtl(@RequestParam("CHALANDTL_NO") Long chalanDtlNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteChalanDtl(chalanDtlNo));
	}

	@RequestMapping("/save-delivery-roll")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDeleveryRoll(dataList));
	}

}
