package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController(value = "Hr1305Controller")
@RequestMapping(value = { "/hr/hr1305" })
@RequiredArgsConstructor
public class Hr1305Controller extends BaseController {

	private final HR1305Service hr1305Service;

	private final hrUploadService uploadService;

	@PostMapping(value = "/save-increment")
	public AppResponse saveIncrement(@RequestBody List<HrIncrement> data) throws Exception {

		Map<String, Object> response = new HashMap<>();

		if (data == null) {
			response.put("error", "Request data should be null or empty");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(data);
		}

		return hr1305Service.saveIncrement(data);
	}

	@PostMapping(value = "/get-valid-emp-from-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getValidEmpFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}
		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(hr1305Service.getValidEmpFromExcel(convertedJsonData));
	}
	
	@PostMapping(value = "/calc-mass-increment")
	public AppResponse calcMassIncrement(@RequestBody List<HrIncrement> data) throws Exception {
		Map<String, Object> response = new HashMap<>();

		if (data == null) {
			response.put("error", "Request data should be null or empty");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(data);
		}
		return hr1305Service.calcMassIncrement(data);
	}

	@PostMapping(value = "/increment-mass-val-check")
	public AppResponse incrementMassValCheck(@RequestBody List<Map<String, Object>> data) throws Exception {
		Map<String, Object> response = new HashMap<>();

		if (data == null) {
			response.put("error", "Request data should be null or empty");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(data);
		}
		return hr1305Service.incrementMassValCheck(data);
	}

}
