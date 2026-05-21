/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.dto.SL1023Dto;
import com.pridesyserp.sl.jpa.entity.SlReturn;
import com.pridesyserp.sl.service.SL1023Service;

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
 * @author Md. Meher Dewan
 */
@RestController(value = "Sl1023Controller")
@RequestMapping(value = { "/sl/sl1023" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1023Controller extends BaseController {

	@Autowired
	SL1023Service service;

	@RequestMapping("/save-realization-account-setup")
	public AppResponse saveBillCollection(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
	}

}
