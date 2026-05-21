/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1291Service;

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
 * @author Md. Meher Dewan on 3 December 2025
 */

@RestController
@RequestMapping(value = { "/in/in1291" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1291Controller extends BaseController {

	@Autowired
	IN1291Service service;

	@RequestMapping("/save-issue-from-sub-store")
	public AppResponse saveIssueFromSubStore(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveIssueFromSubStore(data));
	}

	 @RequestMapping("/process-stock-qty")
	    public AppResponse procGetStockQty(@RequestBody List<Map<String, Object>> dataList) {
	        return AppResponse.build(HttpStatus.OK).body(service.procGetStockQty(dataList));
	    }
}
