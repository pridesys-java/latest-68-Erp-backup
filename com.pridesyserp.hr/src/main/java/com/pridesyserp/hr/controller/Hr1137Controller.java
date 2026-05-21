/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1137Dto;
import com.pridesyserp.hr.dto.HrCompanyDto;
import com.pridesyserp.hr.jpa.entity.BmPeriod;
import com.pridesyserp.hr.jpa.entity.HrBasicFormulaSetup;
import com.pridesyserp.hr.jpa.entity.HrDefaultSetup;
import com.pridesyserp.hr.jpa.entity.HrDocFormat;
import com.pridesyserp.hr.jpa.entity.HrHourcountdtl;
import com.pridesyserp.hr.jpa.entity.HrJobcardOuttime;
import com.pridesyserp.hr.jpa.entity.HrJoblocation;
import com.pridesyserp.hr.jpa.entity.HrOthourrange;
import com.pridesyserp.hr.jpa.entity.HrSalaryBank;
import com.pridesyserp.hr.jpa.entity.HrSalarylineDisplay;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.jpa.entity.HrWorkdaycntElement;
import com.pridesyserp.hr.service.HR1137Service;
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
 * HR_1137 Company Wise Configuration
 */
@RestController(value = "Hr1137Controller")
@RequestMapping(value = { "/hr/hr1137" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1137Controller extends BaseController {

	@Autowired
	HR1137Service service;

	@RequestMapping("/save")
	public AppResponse save(@RequestBody HR1137Dto data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItems(data));
	}

	@RequestMapping("/save-salary-line")
	public AppResponse saveSalarayLine(@RequestBody List<HrSalarylineDisplay> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalarayLine(dataList));
	}

	@RequestMapping("/save-salary-bank")
	public AppResponse saveSalaryBank(@RequestBody List<HrSalaryBank> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSalaryBank(dataList));
	}

	@RequestMapping("/save-job-location")
	public AppResponse saveJobLocation(@RequestBody List<HrJoblocation> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveJobLocation(dataList));
	}

	@RequestMapping("/save-job-card-out-time")
	public AppResponse saveJobCardOutTime(@RequestBody List<HrJobcardOuttime> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveJobCardOutTime(dataList));
	}

	@RequestMapping("/save-hour-count")
	public AppResponse savehourCountDtl(@RequestBody List<HrHourcountdtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savehourCountDtl(dataList));
	}

	@RequestMapping("/save-company")
	public AppResponse saveCompany(@RequestBody HrCompanyDto data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCompany(data));
	}

	@RequestMapping("/save-transfer")
	public AppResponse saveTransfer(@RequestBody List<HrTransfer> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTranfer(dataList));
	}

	@RequestMapping("/save-bm-periods")
	public AppResponse saveBmPeriod(@RequestBody List<BmPeriod> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBmPeriod(dataList));
	}

	@RequestMapping("/save-doc-format")
	public AppResponse saveBmPeriod(@RequestBody HrDocFormat data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDocFormat(data));
	}

	@RequestMapping("/save-ot-hour-range")
	public AppResponse saveOthourRange(@RequestBody List<HrOthourrange> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOthourRange(dataList));
	}

	@RequestMapping("/save-basic-formula-set-up")
	public AppResponse saveBasicFormulaSetup(@RequestBody List<HrBasicFormulaSetup> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBasicFormulaSetup(dataList));
	}

	@RequestMapping("/save-work-element")
	public AppResponse saveWorkdaycntElement(@RequestBody List<HrWorkdaycntElement> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveWorkdaycntElement(dataList));
	}

	@RequestMapping("/save-default-setup")
	public AppResponse saveDefaultSetup(@RequestBody HrDefaultSetup data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveDefaultSetup(data));
	}

}