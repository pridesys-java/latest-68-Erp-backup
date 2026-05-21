/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrBblc;
import com.pridesyserp.gr.service.GR1802Service;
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
 *
 * @author LENOVO
 */
@RestController(value = "Gr1802Controller")
@RequestMapping(value = { "/gr/gr1802" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Gr1802Controller extends BaseController {

	@Autowired
	GR1802Service service;

	@RequestMapping("/save-bb-lc")
	public AppResponse saveSBblc(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblc(data));
	}

	@RequestMapping("/save-lc-addi-col")
	public AppResponse saveBblcaddicol(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblcaddicol(data));
	}

	@RequestMapping("/save-lc-dependency")
	public AppResponse saveBblcdependency(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblcdependency(dataList));
	}

	@RequestMapping("/save-lc-pi")
	public AppResponse saveBblcpi(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblcpi(dataList));
	}

	@RequestMapping("/save-lc-terms")
	public AppResponse saveBblcterms(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblcterms(dataList));
	}

	@RequestMapping("/remove-bb-lc")
	public AppResponse delete(@RequestParam("BBLC_NO") Long bbLcNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(bbLcNo));
	}

	@RequestMapping("/save-terms-condition")
	public AppResponse saveTermscondition(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTermscondition(dataList));
	}

	@RequestMapping("/save-lc-addi-col-head")
	public AppResponse saveBblcaddicolhead(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBblcaddicolhead(dataList));
	}

	@RequestMapping("/proc-create-amendment")
	public AppResponse procCreateAmendement(@RequestBody GrBblc data) {
		return AppResponse.build(HttpStatus.OK).body(service.procCreateAmendement(data));
	}

	@RequestMapping("/proc-lc-delete")
	public AppResponse procBblcDelete(@RequestBody GrBblc data) {
		return AppResponse.build(HttpStatus.OK).body(service.procBblcDelete(data));
	}

	@RequestMapping("/proc-pending-task-list")
	public AppResponse procPendingTaskList(@RequestBody GrBblc data) {
		return AppResponse.build(HttpStatus.OK).body(service.procPendingTaskList(data));
	}

	@RequestMapping("/proc-pass-approve")
	public AppResponse procPassApprove(@RequestBody GrBblc data) {
		return AppResponse.build(HttpStatus.OK).body(service.procPassApprove(data));
	}

	@RequestMapping("/proc-approve")
	public AppResponse procApprove(@RequestBody GrBblc data) {
		return AppResponse.build(HttpStatus.OK).body(service.procApprove(data));
	}

	@RequestMapping("/proc-notify-marchent")
	public AppResponse procNotifyMarchent(@RequestParam("BBLC_NO") Long bbLcNo) {
		return AppResponse.build(HttpStatus.OK).body(service.procNotifyMarchent(bbLcNo));
	}

}
