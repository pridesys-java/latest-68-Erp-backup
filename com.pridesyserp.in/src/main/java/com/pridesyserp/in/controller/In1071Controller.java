/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.service.IN1008Service;
import com.pridesyserp.in.service.IN1071Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 07 September 2025
 */

@RestController(value = "In1071Controller")
@RequestMapping(value = { "/in/in1071" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class In1071Controller extends BaseController {

	@Autowired
	IN1071Service service;

	@RequestMapping("/save-master-setup-purchase")
	public AppResponse saveMasterSetupPurchase(@RequestBody Map<String, Object> data) {
		return service.saveMasterSetupPurchase(data);
	}

	@RequestMapping("/save-supplier-type")
	public AppResponse saveSupplierType(@RequestBody Map<String, Object> data) {
		return service.saveSupplierType(data);
	}

	@RequestMapping("/save-itemdtl-supplier")
	public AppResponse saveItemdtlSupplier(@RequestBody List<Map<String, Object>> data) {
		return service.saveItemdtlSupplier(data);
	}

	@RequestMapping("/save-invoice-document")
	public AppResponse saveInvoiceDocument(@RequestBody List<Map<String, Object>> data) {
		return service.saveInvoiceDocument(data);
	}

	@RequestMapping("/save-sl-doctype")
	public AppResponse saveSlDoctype(@RequestBody List<Map<String, Object>> data) {
		return service.saveSlDoctype(data);
	}

}
