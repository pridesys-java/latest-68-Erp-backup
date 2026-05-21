/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSpeallded;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.service.HR1002Service;
import com.pridesyserp.hr.service.HR1011Service;
import com.pridesyserp.hr.service.HR1276Service;
import com.pridesyserp.hr.service.hrUploadService;

import java.util.HashMap;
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
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * HR_1011 Special Allowance And Dedication
 */
@RestController(value = "Hr1011Controller")
@RequestMapping(value = { "/hr/hr1011" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1011Controller extends BaseController {

	@Autowired
	HR1011Service service;

	@Autowired
	private hrUploadService hrUploadService;

	@Autowired
	HR1276Service hr1276Service;

	@Autowired
	HR1011Service hr1011Service;

	@Autowired
	HR1002Service hr1002Service;

	@Autowired
	HrEmpRepo hrEmpRepo;

	@RequestMapping("/save-allowance-deduction")
	public AppResponse save(@RequestBody HrSpeallded data) {
		return AppResponse.build(HttpStatus.OK).body(service.save(data));
	}

	@RequestMapping("/remove-allowance-deduction")
	public AppResponse delete(@RequestParam("SPALLDED_NO") Long spallededNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(spallededNo));
	}

//    
	@RequestMapping("/get-copy-one")
	public AppResponse getCopyOne(@RequestBody HrSpeallded data) {
		return AppResponse.build(HttpStatus.OK).body(service.getCopyOne(data));
	}

	@RequestMapping("/get-excel-sheet-data")
	public AppResponse getDatExcelSheet(@RequestBody HrSpeallded data) {
		return AppResponse.build(HttpStatus.OK).body(service.getDatExcelSheet(data));
	}

	@RequestMapping(value = "/get-emp-data-by-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse convertExcelToJson(@RequestParam("file") MultipartFile file, @RequestParam("PERCENT_ON") String percentOn) throws Exception {

		Map<String, Object> response = new HashMap<>();

		if (file.isEmpty()) {
			response.put("error", "No file uploaded");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = hrUploadService.convertExcelToJson(file);

		Map<String, Object> hrEmpList = hr1011Service.getHrEmpDataByEmpNo(convertedJsonData, percentOn);

		return AppResponse.build(HttpStatus.OK).body(hrEmpList);
	}

}