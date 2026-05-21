package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAppInfoComNote;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pridesyserp.hr.service.HR1310Service;
import com.pridesyserp.hr.service.hrUploadService;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = { "/hr/hr1310" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1310Controller extends BaseController {

	private final HR1310Service hr1310Service;

	@RequestMapping("/save-earn-leave-exception")
	public AppResponse saveEarnLeaveException(@RequestBody Map<String, Object> data) {
		return hr1310Service.saveEarnLeaveException(data);
	}

	@PostMapping(value = "/get-emp-data-by-excel-info", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getEmpDataExcelInfo(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<String> convertedJsonData = hr1310Service.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(hr1310Service.getEmpDataExcelInfo(convertedJsonData));
	}

}
