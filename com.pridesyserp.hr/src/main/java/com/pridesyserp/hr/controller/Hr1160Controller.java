/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.service.HR1160Service;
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
@RestController(value = "Hr1160Controller")
@RequestMapping(value = { "/hr/hr1160" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1160Controller extends BaseController {

	private final HR1160Service hr1160Service;

	private final hrUploadService uploadService;

	@RequestMapping("/save-attendence")
	public AppResponse saveAttendance(@RequestBody List<HrAttendance> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr1160Service.saveAttendance(dataList));
	}

	@RequestMapping("/proc-get-attendance")
	public AppResponse saveAttendance(@RequestBody HrAttendance data) {
		return AppResponse.build(HttpStatus.OK).body(hr1160Service.processGetAttendance(data));
	}

	@PostMapping(value = "/approve-emp-attendance-by-excel-upload", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse approveEmpAttendanceByExcelUpload(@RequestParam("file") MultipartFile file) throws Exception {
		Map<String, Object> response = new HashMap<>();
		if (file == null || file.isEmpty()) {
			response.put("error", "Your file was not found or is not valid. Please upload a valid file.");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);
		return AppResponse.build(HttpStatus.OK)
				.body(hr1160Service.approveEmpAttendanceByExcelUpload(convertedJsonData));
	}

}
