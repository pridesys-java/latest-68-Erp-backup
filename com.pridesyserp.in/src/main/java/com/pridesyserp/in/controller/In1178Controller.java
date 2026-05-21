/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.in.jpa.entity.InStoreGroup;
import com.pridesyserp.in.jpa.entity.InStoretype;
import com.pridesyserp.in.jpa.entity.SaLoc;
import com.pridesyserp.in.service.IN1178Service;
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
 * IN_1178 SETUP STORE
 */
@RestController(value = "In1178Controller")
@RequestMapping(value = { "/in/in1178" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1178Controller extends BaseController {

	@Autowired
	IN1178Service service;

	@RequestMapping("/save-loc")
	public AppResponse saveItemLoad(@RequestBody Map<String, Object> data) {
		return service.saveLoc(data);
	}

	@RequestMapping("/remove-loc")
	public AppResponse delete(@RequestParam("LOC_NO") Long locNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(locNo));
	}

	@RequestMapping("/save-store-group")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveStoreGroup(dataList));
	}

	@RequestMapping("/save-store-type")
	public AppResponse saveStoreType(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveStoreType(dataList));
	}

	@RequestMapping("/remove-store-type")
	public AppResponse deleteStoretype(@RequestParam("STRTYPE_NO") Long strTypeNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteStoreType(strTypeNo));
	}

}
