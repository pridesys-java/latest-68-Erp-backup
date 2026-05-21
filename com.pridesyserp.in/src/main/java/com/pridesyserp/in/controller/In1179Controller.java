/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.service.IN1179Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/*
 * IN_1179 Setup Transaction
 */

@RestController(value = "In1179Controller")
@RequestMapping(value = { "/in/in1179" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1179Controller extends BaseController {

	@Autowired
	IN1179Service service;

	@RequestMapping("/save-setup-transaction")
	public AppResponse saveSetupTransaction(@RequestBody Map<String, Object> data) {
		return service.saveSetupTransaction(data);
	}

}
