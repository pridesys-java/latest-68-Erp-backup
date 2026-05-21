/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.service.HR1156Service;
import java.util.List;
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
@RestController(value = "Hr1156Controller")
@RequestMapping(value = { "/hr/hr1156" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1156Controller extends BaseController {

	@Autowired
	HR1156Service service;

	@RequestMapping("/save-attendance")
	public AppResponse saveAttendance(@RequestBody List<HrAttendance> dataList) {
		return service.saveAttendance(dataList);
	}

	@RequestMapping("/proc-get-correction-data")
	public AppResponse processGetCurrectionData(@RequestBody HrAttendance data) {
		return AppResponse.build(HttpStatus.OK).body(service.processGetCurrectionData(data));
	}

	@RequestMapping("/remove-attendance")
	public AppResponse delete(@RequestBody List<HrAttendance> dataList) {
		return service.processDelete(dataList);
	}

	@RequestMapping("/get-adjust-time")
	public AppResponse saveAllowdedExcp(@RequestBody List<HrAttendance> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.processGeAdjustTime(dataList));
	}

	@RequestMapping("/proc-correction-data")
	public AppResponse saveAttendance(@RequestBody HrAttendance data) {
		return AppResponse.build(HttpStatus.OK).body(service.processCurrectionData(data));
	}

	@RequestMapping("/proc-absent-correction") /* check lock before correction */
	public AppResponse processAbsentCurrection(@RequestBody List<HrAttendance> dataList) {
		return service.processAbsentCurrection(dataList);
	}

}
