/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.bi.controller;

import com.pridesyserp.bi.service.BI1001Service;
import com.pridesyserp.core.model.AppResponse;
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
import org.springframework.web.bind.annotation.*;

/**
 * @author Md. Meher Dewan on 27 October 2025
 */

@RestController
@RequestMapping(value = { "/bi/bi1001" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class BI1001Controller extends BaseController {

	@Autowired
	BI1001Service service;

	@RequestMapping("/save-bi-report-template")
	public AppResponse saveBiReportTemplate(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBiReportTemplate(data));
	}

	@RequestMapping("/save-bi-dynamic-report-params")
	public AppResponse saveBiDynamicReportParams(@RequestBody Map<String, Object> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBiDynamicReportParams(data));
	}

	@PostMapping(value = "/get-user-wise-sources-info", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public AppResponse getUserWiseSourcesInfo(@RequestParam("USER_NO") String userNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getUserWiseSourcesInfo(userNo));
	}

	@PostMapping(value = "/get-report-template-by-user", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public AppResponse getReportTemplateByUser(@RequestParam("USER_NO") String userNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getReportTemplateByUser(userNo));
	}

	@PostMapping(value = "/get-report-template-for-edit", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public AppResponse getReportTemplateForEdit(@RequestParam("USER_NO") String userNo,
			@RequestParam("REPORT_TEMPLATE_NO") String reportTemplateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getReportTemplateForEdit(userNo, reportTemplateNo));
	}

	@PostMapping(value = "/get-report-result", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public AppResponse getReportResult(@RequestParam("USER_NO") String userNo,
			@RequestParam("REPORT_TEMPLATE_NO") String reportTemplateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getReportResult(userNo, reportTemplateNo));
	}

	@PostMapping(value = "/get-template-views-info", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse getTemplateViewsInfo(@RequestParam("USER_NO") String userNo,
			@RequestParam("REPORT_TEMPLATE_NO") String reportTemplateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getTemplateViewsInfo(userNo, reportTemplateNo));
	}

	@PostMapping(value = "/get-sys-context-lov", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse getSysContextLov(@RequestBody Map<String, Object> request) {
		Long detailId = request.get("USER_GRANTOBJ_DETAIL_NO") != null
				? Long.parseLong(request.get("USER_GRANTOBJ_DETAIL_NO").toString())
				: 0L;

		return AppResponse.build(HttpStatus.OK).body(service.getSysContextLov(detailId));
	}

	@PostMapping(value = "/add-user-filter", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse addUserFilter(@RequestParam("USER_NO") String userNo,
			@RequestParam("COMPANY_NO") String companyNo, @RequestParam("REPORT_TEMPLATE_NO") String templateNo,
			@RequestParam("WHERE_CLAUSE") String whereClause) {
		return AppResponse.build(HttpStatus.OK).body(service.addUserFilter(userNo, templateNo, companyNo, whereClause));
	}

	@PostMapping(value = "/get-user-filter", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse getUserFilter(@RequestParam("USER_NO") String userNo,
			@RequestParam("COMPANY_NO") String companyNo, @RequestParam("REPORT_TEMPLATE_NO") String templateNo) {
		return AppResponse.build(HttpStatus.OK).body(service.getUserFilter(userNo, templateNo, companyNo));
	}

	@GetMapping(value = "/raw-data/{REPORT_TYPE}", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse getRawData(@RequestParam("USER_NO") String userNo, @RequestParam("COMPANY_NO") String companyNo,
			@RequestParam("REPORT_TEMPLATE_NO") String reportNo, @RequestParam("WHERE_CLAUSE") String whereClause,
			@RequestParam("PAGE_ORIANTATION") String pageOriantation, @RequestParam("PAGE_TYPE") String pageType,
			@RequestParam("REPORT_TYPE") String reportType) {
		return AppResponse.build(HttpStatus.OK).body(
				service.getRawData(userNo, companyNo, reportNo, whereClause, pageOriantation, pageType, reportType));
	}

}
