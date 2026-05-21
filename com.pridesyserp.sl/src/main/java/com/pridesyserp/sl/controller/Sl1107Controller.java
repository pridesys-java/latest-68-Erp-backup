/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.AcBankdtl;
import com.pridesyserp.sl.jpa.entity.InItemCompPolSetup;
import com.pridesyserp.sl.jpa.entity.InItemCompPolTrancSetup;
import com.pridesyserp.sl.jpa.entity.SlConfig;
import com.pridesyserp.sl.jpa.entity.SlHrBu;
import com.pridesyserp.sl.jpa.entity.SlItemOrganicSetup;
import com.pridesyserp.sl.jpa.entity.SlSalesType;
import com.pridesyserp.sl.jpa.entity.SlSalestypeSalesAcc;
import com.pridesyserp.sl.service.SL1107Service;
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
 * @author Md. Meher Dewan
 */

@RestController(value = "Sl1107Controller")
@RequestMapping(value = { "/sl/sl1107" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Sl1107Controller extends BaseController {

	@Autowired
	SL1107Service service;

	@RequestMapping("/save-ac-bank-dtl")
	public AppResponse saveAcBankDtl(@RequestBody List<Map<String, Object>> dtlList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAcBankDtl(dtlList));
	}

	@RequestMapping("/save-sl-config-single")
	public AppResponse saveSlConfigSingle(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlConfigSingle(master));
	}
	
	@RequestMapping("/save-hr-bu-master-list")
	public AppResponse saveHrBuMasterList(@RequestBody List<Map<String, Object>> masterList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrBuMasterList(masterList));
	}

	@RequestMapping("/save-salestype-sales-acc")
	public AppResponse saveSalestypeSalesAcc(@RequestBody List<Map<String, Object>> masterList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalestypeSalesAcc(masterList));
	}
	
	@RequestMapping("/save-sl-sales-type")
	public AppResponse saveSlSalestype(@RequestBody List<Map<String, Object>> masterList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlSalestype(masterList));
	}
	
	@RequestMapping("/save-in-item-comp-pol-setup")
	public AppResponse saveInItemCompPolSetup(@RequestBody Map<String, Object> master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemCompPolSetup(master));
	}
	
	@RequestMapping("/save-in-item-comp-pol-tran-setup")
	public AppResponse saveInItemCompPolTranSetup(@RequestBody List<Map<String, Object>> master) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInItemCompPolTranSetup(master));
	}
	
	@RequestMapping("/save-sl-item-organic-setup")
	public AppResponse saveSlItemOrganicSetup(@RequestBody List<Map<String, Object>> dtl) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSlItemOrganicSetup(dtl));
	}
	
}
