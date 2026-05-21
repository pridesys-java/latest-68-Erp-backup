/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.app.AppConstants;
import com.pridesyserp.hr.dto.HR1045Dto;
import com.pridesyserp.hr.jpa.entity.HrFseleaverule;
import com.pridesyserp.hr.jpa.entity.HrFsgratutyruleDuraSlab;
import com.pridesyserp.hr.jpa.entity.HrFspfrule;
import com.pridesyserp.hr.jpa.entity.HrFstype;
import com.pridesyserp.hr.service.HR1045Service;

import java.sql.SQLException;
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
 * HR_1045 Final Settlement Rule
 */
@RestController(value = "Hr1045Controller")
@RequestMapping(value = { "/hr/hr1045" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1045Controller extends BaseController {

	@Autowired
	HR1045Service service;

	@RequestMapping("/save-fs-type")
	public AppResponse save(@RequestBody HrFstype data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveFsType(data));
	}

	@RequestMapping("/remove")
	public AppResponse delete(@RequestBody HrFstype data) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(data));
	}

	@RequestMapping("/save-job-title-pv")
	public AppResponse savePv(@RequestBody List<HrFspfrule> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveJobTitlePV(dataList));
	}

	@RequestMapping("/save-job-title-leave")
	public AppResponse saveLeave(@RequestBody List<HrFseleaverule> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveJobTitleLeave(dataList));
	}

	@RequestMapping("/save-mass-entry")
	public AppResponse save(@RequestBody HR1045Dto data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveItems(data));
	}

	@RequestMapping("/save-hr-fsgratuityrule-dura-slab")
	public AppResponse saveHrFsgratutyruleDuraSlab(@RequestBody List<HrFsgratutyruleDuraSlab> listData) {
		try {
			return service.saveHrFsgratutyruleDuraSlab(listData);
		} catch (SQLException e) {
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR)
					.message(AppConstants.FAIL + ": " + e.getMessage()).body("");
		}
	}

}
