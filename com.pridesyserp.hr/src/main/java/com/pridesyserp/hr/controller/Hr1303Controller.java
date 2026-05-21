/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAppInfo;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.service.HR1303Service;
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
 * @author Asif Ahmed on 09-Oct-22
 */
@RestController(value = "Hr1303Controller")
@RequestMapping(value = { "/hr/hr1303" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1303Controller extends BaseController {

	private final HR1303Service service;

	private final hrUploadService uploadService;

	@RequestMapping("/save-app-info")
	public AppResponse saveHealth(@RequestBody List<HrAppInfo> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveMobileAllowance(dataList));
	}

	@PostMapping(value = "/save-transfer")
    public AppResponse saveTransfer(@RequestBody List<HrTransfer> data) throws Exception {

        Map<String, Object> response = new HashMap<>();

        if (data == null) {
            response.put("error", "Request data should be null or empty");
            return AppResponse.build(HttpStatus.BAD_REQUEST).body(data);
        }

        return AppResponse.build(HttpStatus.OK).body(service.saveTransfer(data));
    }
	
	@PostMapping(value = "/get-emp-transfer-data-from-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse getTransferDataFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(service.getTransferDataFromExcel(convertedJsonData));
	}

}
