/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvSalExcp;
import com.pridesyserp.hr.jpa.entity.HrSalaryAllowDed;
import com.pridesyserp.hr.service.HR1175Service;
import com.pridesyserp.hr.service.HR1176Service;
import com.pridesyserp.hr.service.HR1305Service;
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

/**
 *
 * @author LENOVO
 */
@RestController(value = "Hr1175Controller")
@RequestMapping(value = { "/hr/hr1175" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1175Controller extends BaseController {

	private final HR1175Service hr11175Service;
	private final hrUploadService uploadService;

	@RequestMapping("/save-hr-loanadv-sal-excp")
	public AppResponse saveLoanadvSalExcp(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr11175Service.saveLoanadvSalExcp(dataList));
	}

	@PostMapping(value = "/get-emp-data-by-excel-info", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getEmpDataByExcelInfo(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(hr11175Service.getEmpDataByExcelInfo(convertedJsonData));
	}

}
