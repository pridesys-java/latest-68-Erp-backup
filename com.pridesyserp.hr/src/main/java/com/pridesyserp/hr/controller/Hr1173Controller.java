/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanadvSalExcp;
import com.pridesyserp.hr.jpa.entity.HrSalaryAllowDed;
import com.pridesyserp.hr.service.HR1173Service;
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
 * @author Md. Meher Dewan on 31st July 2025
 */

@RestController(value = "Hr1173Controller")
@RequestMapping(value = { "/hr/hr1173" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1173Controller extends BaseController {

	private final HR1173Service hr1173Service;

	@RequestMapping("/save-hr-emppayroll-ini")
	public AppResponse saveHrEmppayrollIni(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(hr1173Service.saveHrEmppayrollIni(data));
	}

	@RequestMapping("/save-hr-emp-fixed-element")
	public AppResponse saveHrEmpfixedelement(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr1173Service.saveHrEmpfixedelement(dataList));
	}
	
	@RequestMapping("/save-hr-emp-payroll-setup")
	public AppResponse saveHrEmpPayrollSetup(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr1173Service.saveHrEmpPayrollSetup(dataList));
	}
	
	@RequestMapping("/save-payroll-dtl-upd-ins")
	public AppResponse savePayrollDtlUpdIns(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(hr1173Service.savePayrollDtlUpdIns(dataList));
	}

}
