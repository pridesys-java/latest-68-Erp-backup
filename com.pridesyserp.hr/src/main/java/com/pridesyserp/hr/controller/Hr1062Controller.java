/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1062Dto;
import com.pridesyserp.hr.jpa.entity.HrSchedulepol;
import com.pridesyserp.hr.service.HR1062Service;
import com.pridesyserp.hr.service.HR1305Service;
import com.pridesyserp.hr.service.hrUploadService;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * HR_1062 Roster Status
 */
@RestController(value = "Hr1062Controller")
@RequestMapping(value = { "/hr/hr1062" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1062Controller extends BaseController {

	private final HR1062Service service;

	private final hrUploadService uploadService;

	@RequestMapping("/save-schdule-pol")
	public AppResponse save(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
	}

	@RequestMapping("/update-schdule-pol")
	public AppResponse updateschedulePool(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.updateschedulePool(dataList));
	}

	@RequestMapping("/save-interchange-schdule-pol")
	public AppResponse saveInterchangechedulePool(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInterchangechedulePool(dataList));
	}

	@RequestMapping("/add-schdule-pol")
	public AppResponse saveschedulePool(@RequestBody List<HrSchedulepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveschedulePool(dataList));
	}

	@RequestMapping("/save-temp-data")
	public AppResponse saveTempData(@RequestBody List<HR1062Dto> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTempData(dataList));
	}

	@RequestMapping("/remove-temp-data")
	public AppResponse periodClose() {
		service.deleteTemData();
		return AppResponse.build(HttpStatus.OK);
	}

	@PostMapping(value = "/get-valid-emp-from-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getValidEmpFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(service.getValidEmpNameByExcel(convertedJsonData));
	}

}
