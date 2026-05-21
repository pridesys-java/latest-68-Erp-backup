/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbalMst;
import com.pridesyserp.hr.service.HR1150Service;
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
@RestController(value = "Hr1150Controller")
@RequestMapping(value = { "/hr/hr1150" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1150Controller extends BaseController {

	@Autowired
	HR1150Service service;

	private final hrUploadService uploadService;

	@RequestMapping("/save-leave-op-bal")
	public AppResponse saveAttnExceptionMst(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLeaveopbalMst(data));
	}

	@RequestMapping("/remove-earn-leave")
	public AppResponse delete(@RequestParam("MST_TRAN_NO") Long mstNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(mstNo));
	}

	@PostMapping(value = "/get-emp-earn-leave-data-from-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getEarnLeaveDataFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<String> convertedJsonData = service.convertExcelToJson(file);
		return AppResponse.build(HttpStatus.OK).body(service.getEmpDataExcelInfo(convertedJsonData));
	}

}
