/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrPolProcessHis;
import com.pridesyserp.hr.jpa.entity.HrPolempMaster;
import com.pridesyserp.hr.jpa.repo.HrPolProcessHisRepo;
import com.pridesyserp.hr.service.HR1163Service;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.util.List;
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
@RestController(value = "Hr1163Controller")
@RequestMapping(value = { "/hr/hr1163" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1163Controller extends BaseController {

	private final HR1163Service service;

	@RequestMapping("/save-pol-emp-master")
	public AppResponse savePolempMaster(@RequestBody HrPolempMaster data) {
		return AppResponse.build(HttpStatus.OK).body(service.savePolempMaster(data));
	}

	@RequestMapping("/proc-save-employee")
	public AppResponse saveAttendance(@RequestBody List<HrPolempMaster> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.processSaveEmp(dataList));
	}

	@RequestMapping("/remove-pol-emp-master")
	public AppResponse delete(@RequestParam("POLEMPMASTER_NO") Long serviceNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(serviceNo));
	}

	@RequestMapping("/proc-auto-roster")
	public AppResponse processAutoRoster(@RequestParam(name = "POLEMPMASTER_NO", required = false) Long polEmpMasterNo,
			@RequestParam(name = "ST_DATE", required = false) Date stDate,
			@RequestParam(name = "END_DATE", required = false) Date endDate,
			@RequestParam(name = "ALERT_OPTION", required = false) Long alertOption) {
		return AppResponse.build(HttpStatus.OK)
				.body(service.processAutoRoster(polEmpMasterNo, stDate, endDate, alertOption));

	}

	@RequestMapping("/remove-auto-roster-history")
	public AppResponse removeAutoRosterHistory(@RequestBody List<HrPolProcessHis> dataList) {
		return service.removeAutoRosterHistory(dataList);
	}

}
