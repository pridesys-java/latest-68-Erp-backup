/*
in * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1304Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
//import com.pridesyserp.hr.jpa.entity.HrLoanLimitCal;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.service.HR1304Service;
import com.pridesyserp.hr.service.hrUploadService;

import lombok.RequiredArgsConstructor;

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

@RestController(value = "Hr1304Controller")
@RequestMapping(value = { "/hr/hr1304" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1304Controller extends BaseController {

	private final HR1304Service hr1304Service;

	private final hrUploadService uploadService;

	@RequestMapping("/create-hrloanlimitcal")
	public AppResponse createLoanLimitCal(@RequestBody List<HR1304Dto> data) {
		return AppResponse.build(HttpStatus.OK).body(hr1304Service.createLoanLimitCal(data));
	}

	@RequestMapping("/save-promotion")
	public AppResponse saveTransfer(@RequestBody List<HrTransfer> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr1304Service.savePromotion(dataList));
	}

	@PostMapping(value = "/get-emp-promotion-data-from-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getPromotionDataFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(hr1304Service.getValidEmpFromExcel(convertedJsonData));
	}
	
	@PostMapping(value = "/calc-mass-promotion")
	public AppResponse calcMassPromotion(@RequestBody List<HrTransfer> data) throws Exception {

		Map<String, Object> response = new HashMap<>();

		if (data == null) {
			response.put("error", "Request data should be null or empty");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(data);
		}

		return hr1304Service.calcMassPromotion(data);
	}


}
