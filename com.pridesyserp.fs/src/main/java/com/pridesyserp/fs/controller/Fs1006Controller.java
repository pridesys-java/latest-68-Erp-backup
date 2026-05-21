/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.fs.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.fs.service.Fs1006Service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = { "/fs/fs1006" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Fs1006Controller extends BaseController {

	@Autowired
	Fs1006Service service;

	@RequestMapping("/save-purchase-receive")
	public AppResponse savePurchaseReceive(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.save(master));
	}
	
	@RequestMapping("/save-sales-return-receive")
	public AppResponse saveSalesReturnReceive(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.save(master));
	}

	@RequestMapping("/save-in-location")
	public AppResponse saveInLocation(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInLocation(dataList));
	}

	@RequestMapping("/save-in-item-srl")
	public AppResponse saveInItemsrl(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemsrl(dataList));
	}

}
