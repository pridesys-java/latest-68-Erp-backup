/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.bi.controller;

import com.pridesyserp.bi.constants.Keys;
import com.pridesyserp.bi.constants.Property;
import com.pridesyserp.bi.report.DHTMLReportGenerator;
import com.pridesyserp.bi.report.DynamicReport;
import com.pridesyserp.bi.report.FileFormats;
import com.pridesyserp.bi.report.HeaderFooter;
import com.pridesyserp.bi.service.BI1003Service;
import com.pridesyserp.bi.utils.AppUtils;
import com.pridesyserp.bi.utils.DateParser;
import com.pridesyserp.core.model.AppResponse;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.nio.charset.StandardCharsets;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;

/**
 * @author Md. Meher Dewan on 30 October 2025
 */

@RestController
@RequestMapping(value = { "/bi/bi1001" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class BI1003Controller extends BaseController {

	@Autowired
	BI1003Service service;

	@PostMapping(value = "/generates-report", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE, produces = {
			MediaType.APPLICATION_OCTET_STREAM_VALUE, MediaType.APPLICATION_JSON_VALUE })
	public ResponseEntity<?> getHTML(@RequestParam("REPORT_TYPE") String reportType,
			@RequestParam("USER_NO") String userNo, @RequestParam("REPORT_TEMPLATE_NO") String reportNo,
			@RequestParam("WHERE_CLAUSE") String whereClause, @RequestParam("COMPANY_NO") String companyNo,
			@RequestParam("PAGE_ORIANTATION") String pageOriantation, @RequestParam("SS_CONTEXT") String SS_CONTEXT,
			@RequestParam("PAGE_TYPE") String pageType) {

		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		JSONObject result = new JSONObject();
		byte[] byteArray = null;

		try {
			String currentDate = DateParser.getCurrentDate("dd-MMM-YYYY");
			Map<String, Object> sysContext = new HashMap<>();
			sysContext.put("P_USER_NO", Long.parseLong(userNo));
			service.setSysContext(sysContext);

			if (SS_CONTEXT != null && !SS_CONTEXT.isEmpty() && !SS_CONTEXT.equals("[]")) {
				sysContext = service.parseSysContext(SS_CONTEXT);
				service.setSysContext(sysContext);
			}

			Property property = new Property.PropertyBuilder(userNo, companyNo, reportNo).setWhereClause(whereClause)
					.setDates(sysContext.getOrDefault("P_ST_DATE", currentDate).toString(),
							sysContext.getOrDefault("P_END_DATE", currentDate).toString())
					.build();

			reportType = reportType.toUpperCase();

			switch (reportType) {
			case FileFormats.HTML:
				JasperReportBuilder htmlReport = new DynamicReport.DynamicReportBuilder(property)
						.setPageOriantation(pageOriantation).setPageType(pageType).build().getReport();
				new HeaderFooter.HeaderFooterBuilder(htmlReport, property).build();
				htmlReport.toHtml(outputStream);
				byteArray = outputStream.toByteArray();
				result.put(Keys.DATA, new String(byteArray));
				return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON)
						.body(AppUtils.buildResponse(result).toString());

			case FileFormats.PDF:
				try {
					DHTMLReportGenerator pdfGenerator = new DHTMLReportGenerator(property, property.getSourceSql(),
							FileFormats.PREVIEW);
					byteArray = pdfGenerator.generatePdf();
					return ResponseEntity.ok()
							.header(HttpHeaders.CONTENT_DISPOSITION,
									"attachment; filename=\"" + property.getReportName() + ".pdf\"")
							.contentType(MediaType.APPLICATION_OCTET_STREAM).body(new ByteArrayResource(byteArray));
				} catch (Exception ex) {
					ex.printStackTrace();
					return ResponseEntity.ok().contentType(MediaType.APPLICATION_XHTML_XML)
							.body("No Data found for preview".getBytes(StandardCharsets.UTF_8));
				}

			}

		} catch (Exception ex) {
			JSONObject error = AppUtils.buildError(ex.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON)
					.body(error.toString());
		}

		return ResponseEntity.ok().body("Unsupported report type");
	}

	@PostMapping(value = "/get-template-views-details-info", consumes = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_FORM_URLENCODED_VALUE })
	public AppResponse getTemplateViewsDetailsInfo(@RequestBody Map<String, Object> request) {
		Long userNo = request.get("USER_NO") != null ? Long.parseLong(request.get("USER_NO").toString()) : 0L;
		Long templateNo = request.get("REPORT_TEMPLATE_NO") != null
				? Long.parseLong(request.get("REPORT_TEMPLATE_NO").toString())
				: 0L;

		return AppResponse.build(HttpStatus.OK).body(service.getTemplateViewsDetailsInfo(userNo, templateNo));
	}

}
