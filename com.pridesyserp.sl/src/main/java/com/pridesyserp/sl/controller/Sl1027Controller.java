package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.dto.SL1023Dto;
import com.pridesyserp.sl.dto.SL1027PostUnpostValidaton;
import com.pridesyserp.sl.dto.SL1027PostVaoucher;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.service.SL1027Service;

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
 * @author created by Md. Meher Dewan on 27 November 2024
 */

@RestController(value = "Sl1027Controller")
@RequestMapping(value = { "/sl/sl1027" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1027Controller extends BaseController {

	@Autowired
	SL1027Service service;

	@RequestMapping("/save-sl-collection")
	public AppResponse saveSlCollection(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlCollection(data));
	}
	
	@RequestMapping("/generate-sl-post-voucher")
	public AppResponse generateSlPostVoucher(@RequestBody SL1027PostVaoucher dto) {
		return AppResponse.build(HttpStatus.OK).body(service.generateSlPostVoucher(dto));
	}
	
	@RequestMapping("/post-unpost-validation")
	public AppResponse postUnpostValidation(@RequestBody SL1027PostUnpostValidaton dto) {
		return AppResponse.build(HttpStatus.OK).body(service.postUnpostValidation(dto));
	}

}
