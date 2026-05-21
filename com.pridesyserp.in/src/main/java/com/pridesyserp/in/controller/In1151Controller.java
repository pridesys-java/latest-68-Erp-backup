/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.jpa.entity.InItemsource;
import com.pridesyserp.in.jpa.entity.InStoreitem;
import com.pridesyserp.in.service.IN1151Service;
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
 * IN_1151 Item Setup
 */
@RestController(value = "In1151Controller")
@RequestMapping(value = { "/in/in1151" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1151Controller extends BaseController {

	@Autowired
	IN1151Service service;

	@RequestMapping("/save-item")
	public AppResponse saveItem(@RequestBody Map<String, Object> data) {
		return service.saveItem(data);
	}

	@RequestMapping("/proc-store-item")
	public AppResponse procStoreItem(@RequestBody InItem data) {
		return AppResponse.build(HttpStatus.OK).body(service.procStoreItem(data));
	}

	@RequestMapping("/proc-assign-group-module")
	public AppResponse procAssignGroupModule(@RequestBody InItem data) {
		return AppResponse.build(HttpStatus.OK).body(service.procAssignGroupModule(data));
	}

	@RequestMapping("/proc-group-flag-update")
	public AppResponse procGroupFlagUpdate(@RequestBody InItem data) {
		return AppResponse.build(HttpStatus.OK).body(service.procGroupFlagUpdate(data));
	}

	@RequestMapping("/save-item-source")
	public AppResponse saveDeleveryRoll(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItemSource(dataList));
	}

	@RequestMapping("/save-store-item")
	public AppResponse saveStoreItem(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveStoreItem(dataList));
	}

	@RequestMapping("/remove-item")
	public AppResponse delete(@RequestParam("ITEM_NO") Long itemNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(itemNo));
	}

}
