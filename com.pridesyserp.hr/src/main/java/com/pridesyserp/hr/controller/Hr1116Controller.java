/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrEditorTemplate;
import com.pridesyserp.hr.report.utils.BiHtmlGenerator;
import com.pridesyserp.hr.service.HR1116Service;
import lombok.RequiredArgsConstructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher Dewan on 20 October 2025
 */

@RestController
@RequestMapping("/hr/hr1116")
@RequiredArgsConstructor
public class Hr1116Controller extends BaseController {
	private static final Logger logger = LoggerFactory.getLogger(Hr1116Controller.class);
	private final HR1116Service service;
	private final BiHtmlGenerator htmlGenerator;

	@PostMapping("/save-template")
	public AppResponse saveTemplate(@RequestBody HrEditorTemplate data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTemplate(data));
	}

	@PostMapping(value = "/generate-reports", produces = { MediaType.APPLICATION_OCTET_STREAM_VALUE,
			MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<?> getPdfFiles(@RequestParam(value = "COMPANY_NO", defaultValue = "") String companyNo,
			@RequestParam(value = "EMP_NO", defaultValue = "") String empNo,
			@RequestParam(value = "TEMPLATE_NO", defaultValue = "") Long templateNo,
			@RequestParam(value = "PAGE_TYPE", defaultValue = "A4") String pageType,
			@RequestParam(value = "USER_NO", defaultValue = "") Long userNo,
			@RequestParam(value = "BUSINESS_UNIT_NO", defaultValue = "") String businessUnitNo,
			@RequestParam(value = "GRADE_NO", defaultValue = "") String gradeNo,
			@RequestParam(value = "SHIFT_NO", defaultValue = "") String shiftNo,
			@RequestParam(value = "EMP_TYPE_NO", defaultValue = "") String employeeTypeNo,
			@RequestParam(value = "HR_TYPE_NO", defaultValue = "") String hrTypeNo,
			@RequestParam(value = "JOB_TYPE_NO", defaultValue = "") String jobTypeNo,
			@RequestParam(value = "LINE_NO", defaultValue = "") String lineNo,
			@RequestParam(value = "JOB_TITLE_NO", defaultValue = "") String jobTitleNo,
			@RequestParam(value = "JOB_LOCATION_NO", defaultValue = "") String jobLocationNo,
			@RequestParam(value = "JOIN_START_DATE", defaultValue = "") String joinStartDate,
			@RequestParam(value = "JOIN_END_DATE", defaultValue = "") String joinEndDate,
			@RequestParam(value = "TRN_START_DATE", defaultValue = "") String trnStartDate,
			@RequestParam(value = "TRN_END_DATE", defaultValue = "") String trnEndDate,
			@RequestParam(value = "DURATION_OPERATOR", defaultValue = "") String durationOperator,
			@RequestParam(value = "DURATION_YEAR", defaultValue = "") String durationYear,
			@RequestParam(value = "DURATION_MONTH", defaultValue = "") String durationMonth,
			@RequestParam(value = "DURATION_DAY", defaultValue = "") String durationDay,
//			@RequestParam(value = "WITHOUT_HEADER", defaultValue = "false") boolean withoutHeader,
//			@RequestParam(value = "WITHOUT_FOOTER", defaultValue = "false") boolean withoutFooter,
			@RequestParam(value = "WITHOUT_EMPID", defaultValue = "false") Boolean withoutEmpId,
			@RequestParam(value = "WITHOUT_TAG", defaultValue = "false") Boolean withoutTag,
			@RequestParam(value = "WITHOUT_DATE", defaultValue = "false") Boolean withoutDate,
			@RequestParam(value = "BLANK_HEADER", defaultValue = "false") Boolean blankHeader,
			@RequestParam(value = "HEADER_MARGIN", defaultValue = "2") Float headerMargin,
			@RequestParam(value = "BLANK_FOOTER", defaultValue = "false") Boolean blankFooter,
			@RequestParam(value = "FOOTER_MARGIN", defaultValue = "2") Float footerMargin,
			@RequestParam(value = "DURATION_DATE", defaultValue = "") String durationDate,
			@RequestParam(value = "BANGLA_FOOTER", defaultValue = "false") Boolean banglaFooter) throws Exception {

		try {

			Map<String, Object> companyInfo = service.getCompanyInfo().stream().findFirst().orElse(new HashMap<>());

			Map<String, Object> templateProps = service.getTemplateProps(templateNo);
			Map<String, Object> userProp = service.getUserId(userNo);

			String sourceNo = Objects.toString(templateProps.get("SOURCE_NO"), "");
			Map<String, Object> sourceInfo = service.getSourcInfo(sourceNo);
			String sourceName = Objects.toString(sourceInfo.get("SOURCE_NAME"), "");

			List<Map<String, Object>> empList = service.getTemplateParams(companyNo, sourceName, empNo, businessUnitNo,
					gradeNo, shiftNo, employeeTypeNo, hrTypeNo, jobTypeNo, lineNo, jobTitleNo, jobLocationNo,
					joinStartDate, joinEndDate, trnStartDate, trnEndDate, durationOperator, durationYear, durationMonth,
					durationDay, durationDate);

			if (empList.isEmpty()) {
				return ResponseEntity.noContent().build();
			}

			Map<String, String> fieldTypes = service.hrEditorSourceInfoType(sourceNo, userNo);

			List<String> htmlPages = htmlGenerator.generateHtml(empList, fieldTypes, templateProps, withoutEmpId,
					withoutTag, withoutDate);

			byte[] pdfBytes = htmlGenerator.generateForMultiplePDF(htmlPages,
					Objects.toString(companyInfo.get("COMPANY_NAME"), ""),
					Objects.toString(companyInfo.get("COMPANY_ADDR1"), ""),
					Objects.toString(companyInfo.get("COMPANY_ADDR2"), ""),
					Objects.toString(companyInfo.get("REP_FOOTER1"), ""),
					Objects.toString(companyInfo.get("REP_FOOTER2"), ""),
					Objects.toString(companyInfo.get("REP_FOOTER_DEV"), ""), pageType,
					Objects.toString(companyInfo.get("COMPANY_LOGO"), ""),
					Objects.toString(userProp.get("INT_EMP_ID"), ""), withoutEmpId, blankHeader, blankFooter,
					headerMargin, footerMargin);

			return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF)
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=Report.pdf")
					.body(new ByteArrayResource(pdfBytes));

		} catch (Exception ex) {

			JSONObject error = new JSONObject();
			error.put("status", "error");
			error.put("message", ex.getMessage());

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error.toString());
		}
	}

}