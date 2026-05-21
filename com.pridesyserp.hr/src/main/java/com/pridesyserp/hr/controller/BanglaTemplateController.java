package com.pridesyserp.hr.controller;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.service.BanglaTemplateService;
import java.io.IOException;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.dom4j.DocumentException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author sarker
 */
@RestController
@RequestMapping(value = { "/hr/bangla-template" }, method = RequestMethod.POST, produces = {
		MediaType.ALL_VALUE }, consumes = { MediaType.ALL_VALUE })
public class BanglaTemplateController {

	Logger logger = LoggerFactory.getLogger(BanglaTemplateController.class);

	@Autowired
	AuthService authService;

	@Autowired
	BanglaTemplateService banglaEditorService;

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/sourceAll")
	public AppResponse getHREditorSource(@RequestBody Map<String, Object> params) {

		return banglaEditorService.hrEditorSource(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/test")
	public AppResponse test() {

		return AppResponse.build(HttpStatus.OK).body("OK").message("msg");
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/sourceInfo")
	public AppResponse getHREditorSourceInfo(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getHREditorSourceInfo(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template/list")
	public AppResponse getTemplateList() {
		return banglaEditorService.getTemplateList();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template/checkpermission")
	public AppResponse checkPermission(@RequestBody Map<String, Object> params) {
		return banglaEditorService.checkPermission(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template")
	public AppResponse getTemplateByNo(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getTemplateByNo(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template/add")
	public AppResponse addTemplate(@RequestParam(KEY.TEMPLATE_NAME) String templateName,
			@RequestParam(KEY.SOURCE_NO) String sourceNo, @RequestParam(KEY.DESCR) String descr,
			@RequestParam(KEY.SHARE_TYPE) String shareType, @RequestParam(KEY.SELECTED_USERS) String selectedUsers,
			@RequestParam(KEY.TEMPLATE_BODY) String templateBody, @RequestParam(KEY.USER_NO) String userNo,
			@RequestParam(KEY.COMPANY_NO) String companyNo) {
		return banglaEditorService.addTemplate(templateName, sourceNo, descr, shareType, selectedUsers, templateBody,
				userNo, companyNo);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template/update")
	public AppResponse updateTemplate(@RequestParam(KEY.TEMPLATE_NO) String templateNo,
			@RequestParam(KEY.DESCR) String descr, @RequestParam(KEY.SHARE_TYPE) String shareType,
			@RequestParam(KEY.SELECTED_USERS) String selectedUsers,
			@RequestParam(KEY.TEMPLATE_BODY) String templateBody, @RequestParam(KEY.USER_NO) String userNo,
			@RequestParam(KEY.COMPANY_NO) String companyNo) {
		return banglaEditorService.updateTemplate(templateNo, descr, shareType, selectedUsers, templateBody, userNo,
				companyNo);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/template/delete")
	public AppResponse deactivateReportTemplate(@RequestBody Map<String, Object> params) {
		return banglaEditorService.deactivateReportTemplate(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/fakeUserInfo")
	public AppResponse getFakeUserInfo(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getFakeUserInfo(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/generate-report")
	public void getPDFFIle(@RequestParam(name = KEY.COMPANY_NO, defaultValue = "") String companyNo,
			@RequestParam(name = KEY.EMP_NO, defaultValue = "") String empNo,
			@RequestParam(name = KEY.TEMPLATE_NO, defaultValue = "") String templateNo,
			@RequestParam(name = KEY.PAGE_TYPE, defaultValue = "A4") String pageType,
			@RequestParam(name = KEY.WITHOUT_HEADER, defaultValue = "false") Boolean withoutHeader,
			@RequestParam(name = KEY.WITHOUT_FOOTER, defaultValue = "false") Boolean withoutFooter,
			@RequestParam(name = KEY.WITHOUT_EMPID, defaultValue = "false") Boolean withoutEmpId,
			@RequestParam(name = KEY.WITHOUT_TAG, defaultValue = "false") Boolean withoutTag,
			@RequestParam(name = KEY.WITHOUT_DATE, defaultValue = "false") Boolean withoutDate,
			@RequestParam(name = KEY.BLANK_HEADER, defaultValue = "false") Boolean blankHeader,
			@RequestParam(name = KEY.HEADER_MARGIN, defaultValue = "2") float headerMargin,
			@RequestParam(name = KEY.BLANK_FOOTER, defaultValue = "false") Boolean blankFooter,
			@RequestParam(name = KEY.FOOTER_MARGIN, defaultValue = "2") float footerMargin,
			@RequestParam(name = KEY.USER_NO, defaultValue = "") String userNo,
			@RequestParam(name = KEY.BANGLA_FOOTER, defaultValue = "false") Boolean banglaFooter,
			HttpServletResponse response) throws DocumentException, IOException, com.itextpdf.text.DocumentException {
		banglaEditorService.getPDFFIle(companyNo, empNo, templateNo, pageType, withoutHeader, withoutFooter,
				withoutEmpId, withoutTag, withoutDate, blankHeader, headerMargin, blankFooter, footerMargin, userNo,
				banglaFooter, response);

	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1116/generate-reports")
	public void getPdfFiles(@RequestParam(name = KEY.COMPANY_NO, defaultValue = "") String companyNo,
			@RequestParam(name = KEY.EMP_NO, defaultValue = "") String empNo,
			@RequestParam(name = KEY.TEMPLATE_NO, defaultValue = "") String templateNo,
			@RequestParam(name = KEY.PAGE_TYPE, defaultValue = "A4") String pageType,
			@RequestParam(name = KEY.USER_NO, defaultValue = "") String userNo,
			@RequestParam(name = KEY.BUSINESS_UNIT_NO, defaultValue = "") String businessUnitNo,
			@RequestParam(name = KEY.GRADE_NO, defaultValue = "") String gradeNo,
			@RequestParam(name = KEY.SHIFT_NO, defaultValue = "") String shiftNo,
			@RequestParam(name = KEY.EMP_TYPE_NO, defaultValue = "") String employeeTypeNo,
			@RequestParam(name = KEY.HR_TYPE_NO, defaultValue = "") String hrTypeNo,
			@RequestParam(name = KEY.JOB_TYPE_NO, defaultValue = "") String jobTypeNo,
			@RequestParam(name = KEY.LINE_NO, defaultValue = "") String lineNo,
			@RequestParam(name = KEY.JOB_TITLE_NO, defaultValue = "") String jobTitleNo,
			@RequestParam(name = KEY.JOB_LOCATION_NO, defaultValue = "") String jobLocationNo,
			@RequestParam(name = KEY.JOIN_START_DATE, defaultValue = "") String joinStartDate,
			@RequestParam(name = KEY.JOIN_END_DATE, defaultValue = "") String joinEndDate,
			@RequestParam(name = KEY.TRN_START_DATE, defaultValue = "") String trnStartDate,
			@RequestParam(name = KEY.TRN_END_DATE, defaultValue = "") String trnEndDate,
			@RequestParam(name = KEY.DURATION_OPERATOR, defaultValue = "") String durationOperator,
			@RequestParam(name = KEY.DURATION_YEAR, defaultValue = "") String durationYear,
			@RequestParam(name = KEY.DURATION_MONTH, defaultValue = "") String durationMonth,
			@RequestParam(name = KEY.DURATION_DAY, defaultValue = "") String durationDay,
			@RequestParam(name = KEY.WITHOUT_HEADER, defaultValue = "false") Boolean withoutHeader,
			@RequestParam(name = KEY.WITHOUT_FOOTER, defaultValue = "false") Boolean withoutFooter,
			@RequestParam(name = KEY.WITHOUT_EMPID, defaultValue = "false") Boolean withoutEmpId,
			@RequestParam(name = KEY.WITHOUT_TAG, defaultValue = "false") Boolean withoutTag,
			@RequestParam(name = KEY.WITHOUT_DATE, defaultValue = "false") Boolean withoutDate,
			@RequestParam(name = KEY.BLANK_HEADER, defaultValue = "false") Boolean blankHeader,
			@RequestParam(name = KEY.HEADER_MARGIN, defaultValue = "2") float headerMargin,
			@RequestParam(name = KEY.BLANK_FOOTER, defaultValue = "false") Boolean blankFooter,
			@RequestParam(name = KEY.FOOTER_MARGIN, defaultValue = "2") float footerMargin,
			@RequestParam(name = KEY.DURATION_DATE, defaultValue = "") String durationDate,
			@RequestParam(name = KEY.BANGLA_FOOTER, defaultValue = "false") Boolean banglaFooter,
			HttpServletResponse response) throws DocumentException, IOException, com.itextpdf.text.DocumentException {

		banglaEditorService.getPdfFiles(companyNo, empNo, templateNo, pageType, userNo, businessUnitNo, gradeNo,
				shiftNo, employeeTypeNo, hrTypeNo, jobTypeNo, lineNo, jobTitleNo, jobLocationNo, joinStartDate,
				joinEndDate, trnStartDate, trnEndDate, durationOperator, durationYear, durationMonth, durationDay,
				withoutHeader, withoutFooter, withoutEmpId, withoutTag, withoutDate, blankHeader, headerMargin,
				blankFooter, footerMargin, durationDate, banglaFooter, response);

	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/business-unit")
	public AppResponse getBusinessUnit() {
		return banglaEditorService.getBusinessUnit();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/grades")
	public AppResponse getGrades() {
		return banglaEditorService.getGrades();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/shifts")
	public AppResponse getShifts() {
		return banglaEditorService.getShifts();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/emp-type")
	public AppResponse getEmployeeType() {
		return banglaEditorService.getEmployeeType();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/hr-type")
	public AppResponse getHrType() {
		return banglaEditorService.getHrType();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/job-type")
	public AppResponse getJobType() {
		return banglaEditorService.getJobType();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/lines")
	public AppResponse getLines() {
		return banglaEditorService.getLines();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/job-title")
	public AppResponse getJobTytle() {
		return banglaEditorService.getJobTytle();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/job-location")
	public AppResponse getJobLocation() {
		return banglaEditorService.getJobLocation();
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/employee")
	public AppResponse getEmployees(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getEmployees(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1117/employee-list-params")
	public AppResponse getEmployeeListParams(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getEmployeeListParams(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1126/source-list-privilege")
	public AppResponse getSourcInfoPrivilege(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getSourcInfoPrivilege(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1126/source-list-privilege/add")
	public AppResponse getSourcInfoPrivilegeAdd(@RequestBody Map<String, Object> params) {
		return banglaEditorService.getSourcInfoPrivilegeAdd(params);
	}

	@RequestMapping(method = RequestMethod.POST, value = "/HR_1126/source-list-privilege/update")
	public AppResponse getSourcInfoPrivilegeUpdate(@RequestBody Map<String, Object> params) {

		return banglaEditorService.getSourcInfoPrivilegeUpdate(params);

	}

}
