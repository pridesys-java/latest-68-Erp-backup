/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlIndContract;
import com.pridesyserp.sl.jpa.entity.SlIndIndent;
import com.pridesyserp.sl.jpa.entity.SlIndInvoice;
import com.pridesyserp.sl.jpa.entity.SlIndOthercondition;
import com.pridesyserp.sl.jpa.entity.SlIndRequisition;
import com.pridesyserp.sl.jpa.entity.SlIndSuppoffer;
import com.pridesyserp.sl.service.SL1039Service;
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
 *
 * @author LENOVO
 */

@RestController(value = "Sl1039Controller")
@RequestMapping(value = { "/sl/sl1039" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1039Controller extends BaseController {

	@Autowired
	SL1039Service service;

	@RequestMapping("/save-sl-ind-invoice")
	public AppResponse saveSlIndInvoice(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlIndInvoice(data));
	}
	
	

}
