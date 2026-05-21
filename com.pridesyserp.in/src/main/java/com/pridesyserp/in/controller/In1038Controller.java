/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurdocacceptance;
import com.pridesyserp.in.service.IN1038Service;
import java.util.List;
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
@RestController(value = "In1038Controller")
@RequestMapping(value = { "/in/in1038" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1038Controller extends BaseController {

	@Autowired
	IN1038Service service;

	@RequestMapping("/save-doc-acceptance")
	public AppResponse saveDocumentAcceptance(@RequestBody List<InPurdocacceptance> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDocumentAcceptance(dataList));
	}

	@RequestMapping("/save-post-voucher")
	public AppResponse savePostVoucher(@RequestBody InPurdocacceptance data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
	}

}
