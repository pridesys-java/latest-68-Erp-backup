/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.INCommonService;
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
 * @author Md. Meher Dewan on 07 September 2025
 */

@RestController(value = "InCommonController")
@RequestMapping(value = { "/in/common" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class InCommonController extends BaseController {

	@Autowired
	INCommonService service;

	@RequestMapping("/item-stock-qty")
	public AppResponse itemStockQty(@RequestBody List<Map<String, Object>> request) {
		return AppResponse.build(HttpStatus.OK).body(service.itemStockQty(request));
	}

}
