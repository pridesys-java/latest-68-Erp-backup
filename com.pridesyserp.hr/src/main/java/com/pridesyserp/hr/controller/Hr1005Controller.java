/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.service.HR1005Service;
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
 * HR_1005 Roster Process
 */

@RestController(value = "Hr1005Controller")
@RequestMapping(value = { "/hr/hr1005" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1005Controller extends BaseController {

	@Autowired
	HR1005Service service;

	@RequestMapping("/save-schedule-pol")
	public AppResponse save(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/roster-create-manually")
	public AppResponse rosterCreateManually(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.rosterCreateManually(dataList));
	}

	@RequestMapping("/sync-holiday")
	public AppResponse syncHoliday(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.syncHoliday(dataList));
	}

	@RequestMapping("/process-automatically")
	public AppResponse processAutomatically(@RequestBody HrSchedulepol data) {
		return AppResponse.build(HttpStatus.OK).body(service.processAutomatically(data));
	}

	@RequestMapping("/create-schedule")
	public AppResponse createSchedule(@RequestBody HrSchedulepol data) {
		return AppResponse.build(HttpStatus.OK).body(service.createSchedule(data));
	}

	@RequestMapping("/day-stat-sync")
	public AppResponse updateDayStatSync(@RequestBody List<HrSchedulepol> data) {
		return AppResponse.build(HttpStatus.OK).body(service.updateDayStatSync(data));
	}
}
