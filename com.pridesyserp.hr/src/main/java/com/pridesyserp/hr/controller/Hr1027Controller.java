/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.Hr1027MassDto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;

import com.pridesyserp.hr.service.HR1027Service;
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
 * HR_1027 Direct Apply and Approval
 */
@RestController(value = "Hr1027Controller")
@RequiredArgsConstructor
@RequestMapping(value = {"/hr/hr1027"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1027Controller extends BaseController {

	private final HR1027Service service;
    private final hrUploadService uploadService;

    @RequestMapping("/save-leave-tran")
    public AppResponse save(@RequestBody HrLeavetran data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/period-balance")
    public AppResponse periodBalance(
            @RequestParam(required = false, name = "LEAVE_NO") Long leaveNo,
            @RequestParam(required = false, name = "EMP_NO") Long empNo,
            @RequestParam(required = false, name = "PERIOD_DATE") Date PeriodDate,
            @RequestParam(required = false, name = "START_PERIOD_DATE") Date stPeriodDate,
            @RequestParam(required = false, name = "END_PERIOD_DATE") Date endPeriodDate,
            @RequestParam(required = false, name = "G_COMPANY_NO") Long gCompanyNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.periodBalance(leaveNo, empNo, PeriodDate, stPeriodDate,
                endPeriodDate, gCompanyNo));
    }

    @RequestMapping("/process-period-balance")
    public AppResponse processApplyIncrement(@RequestBody List<HrLeavetran> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processPeriodBalance(dataList));
    }
    
    @RequestMapping("/remove-leave-trn")
    public AppResponse delete(@RequestParam("LEAVETRAN_NO") Long leaveTran) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(leaveTran));
    }
    @RequestMapping("/remove-leave-trn-approval")
    public AppResponse deleteApproval(@RequestParam("LEAVETRAN_NO") Long leaveTran) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteApproval(leaveTran));
    }
    
    @RequestMapping("/save-all-employee")
    public AppResponse processbuttonOk(@RequestBody List<HrLeavetran> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processbuttonOk(dataList));
    }
    
    @PostMapping(value = "/upload-mass-emp-id-by-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse uploadMassEmpId(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();
		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> convertedJsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(service.uploadMassEmpId(convertedJsonData));
	}
    
    @RequestMapping("/save-mass-emp-leave")
    public AppResponse saveMassEmpLeave(@RequestBody Hr1027MassDto dto) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMassEmpLeave(dto));
    }

}
