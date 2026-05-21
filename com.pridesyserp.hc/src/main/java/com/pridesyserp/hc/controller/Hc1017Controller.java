/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hc.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hc.service.Hc1017Service;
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

@RestController
@RequestMapping(value = { "/hc/hc1017" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hc1017Controller extends BaseController {

	@Autowired
	Hc1017Service service;

	@RequestMapping("/save-hc-sales-contract")
	public AppResponse saveSalesContract(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalesContract(data));
	}

	@RequestMapping("/remove-hc-sales-contract")
	public AppResponse delete(@RequestParam("CONTRACT_NO") Long contractNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(contractNo));
	}

	@RequestMapping("/save-doc-type")
	public AppResponse saveorderTypeHead(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savedocType(dataList));
	}

	@RequestMapping("/save-attachable-proforma-invoice")
	public AppResponse attachableproformainvoice(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.attachableproformainvoice(dataList));
	}

	@RequestMapping("/save-hc-agency")
	public AppResponse saveSlAgency(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlAgency(dataList));
	}

	@RequestMapping("/save-hc-condition")
	public AppResponse saveSlCondition(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlCondition(dataList));
	}

	@RequestMapping("/save-hc-other-condition")
	public AppResponse saveSlOthercondition(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlOthercondition(dataList));
	}

}
