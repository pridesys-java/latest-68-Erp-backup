package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InTrnIsu;
import com.pridesyserp.in.service.IN1065Service;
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
 * @author Md. Meher Dewan
 */

@RestController(value = "In1065Controller")
@RequestMapping(value = { "/in/in1065" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1065Controller extends BaseController {

	@Autowired
	IN1065Service service;

	@RequestMapping("/save-trn-isu-and-receive")
	public AppResponse saveInTrnAndTrnDtl(@RequestBody InTrnIsu data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTrnIsuAndTrnReceive(data));
	}

	@RequestMapping("/delete-trn-isu-and-receive")
	public AppResponse deleteInTrn(@RequestParam("TRN_NO") Long TRN_NO) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteInTrn(TRN_NO));
	}
	
	@RequestMapping("/delete-trndtl-isu-and-receive")
	public AppResponse deleteInTrnDtl(@RequestParam("IN_TRNDTL") Long IN_TRNDTL) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteInTrnDtl(IN_TRNDTL));
	}
}
