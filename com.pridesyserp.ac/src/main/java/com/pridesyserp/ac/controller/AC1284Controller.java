package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1284Service;
import com.pridesyserp.core.model.AppResponse;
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

@RestController(value = "AC1284Controller")
@RequestMapping(value = { "/ac/ac1284" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1284Controller {

	@Autowired
	AC1284Service service;

	@RequestMapping("/save-export-realization-gmt-invoice")
	public AppResponse saveExportRealizationGmtInvoice(@RequestBody Map<String, Object> jsonRequest) {
		return AppResponse.build(HttpStatus.OK).body(service.saveExportRealizationGmtInvoice(jsonRequest));
	}

}
