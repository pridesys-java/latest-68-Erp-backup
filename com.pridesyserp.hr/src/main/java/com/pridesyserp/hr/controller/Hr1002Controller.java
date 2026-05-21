/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.AdditionalInfoBangla;
import com.pridesyserp.hr.jpa.entity.HrAppDualCharge;
import com.pridesyserp.hr.jpa.entity.HrAppeduqual;
import com.pridesyserp.hr.jpa.entity.HrApplang;
import com.pridesyserp.hr.jpa.entity.HrAppskill;
import com.pridesyserp.hr.jpa.entity.HrEduarea;
import com.pridesyserp.hr.jpa.entity.HrEduboard;
import com.pridesyserp.hr.jpa.entity.HrEduinstitute;
import com.pridesyserp.hr.jpa.entity.HrEdulevel;
import com.pridesyserp.hr.jpa.entity.HrEdumajor;
import com.pridesyserp.hr.jpa.entity.HrEmp;
import com.pridesyserp.hr.jpa.entity.HrEmpCardList;
import com.pridesyserp.hr.jpa.entity.HrEmpTermsCondition;
import com.pridesyserp.hr.jpa.entity.HrEmpfamaly;
import com.pridesyserp.hr.jpa.entity.HrExperience;
import com.pridesyserp.hr.jpa.entity.HrInsurance;
import com.pridesyserp.hr.jpa.entity.HrOtherinfo;
import com.pridesyserp.hr.jpa.entity.HrProcertificate;
import com.pridesyserp.hr.jpa.entity.HrTraining;
import com.pridesyserp.hr.jpa.entity.HrWorkerSkill;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.service.HR1002Service;
import com.pridesyserp.hr.service.hrUploadService;
import lombok.RequiredArgsConstructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * HR_1002 Personnel Info.
 */
@RestController(value = "Hr1002Controller")
@RequestMapping(value = { "/hr/hr1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
@RequiredArgsConstructor
public class Hr1002Controller extends BaseController {

	private final HR1002Service service;

	private final hrUploadService uploadService;
	

	@RequestMapping("/save-emp")
	public AppResponse save(@RequestBody HrEmp data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEmp(data));
	}

	@RequestMapping("/get-emp-id")
	public AppResponse getEmpId(@RequestBody HrEmp data) {
		return AppResponse.build(HttpStatus.OK).body(service.getEmpId(data));
	}

	@RequestMapping("/get-emp")
	public AppResponse save(@RequestParam("id") Long id) {

		Optional<HrEmp> emp = service.getEmp(id);

		return AppResponse.build(HttpStatus.OK).body(emp);
	}

	@RequestMapping("/save-card-list")
	public AppResponse saveCardList(@RequestBody List<HrEmpCardList> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCardList(dataList));
	}
	
	@RequestMapping("/save-joining-skill")
	public AppResponse saveWorkerSkill(@RequestBody List<HrWorkerSkill> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveWorkerSkill(dataList));
	}

	@RequestMapping("/save-experiance")
	public AppResponse saveExperiance(@RequestBody List<HrExperience> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveExperiance(dataList));
	}

	@RequestMapping("/save-other-info")
	public AppResponse saveOtherInfo(@RequestBody List<HrOtherinfo> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOtherInfo(dataList));
	}
	
	@RequestMapping("/save-nominee-info")
	public AppResponse saveNomineeInfo(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveNomineeInfo(dataList));
	}
	
	@RequestMapping("/save-pf-nominee-info")
	public AppResponse savePfNomineeInfo(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePfNomineeInfo(dataList));
	}
	
	@RequestMapping("/save-gr-nominee-info")
	public AppResponse saveGrNomineeInfo(@RequestBody List<Map<String, Object>> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveGrNomineeInfo(dataList));
	}

	@RequestMapping("/save-app-skill")
	public AppResponse save(@RequestBody List<HrAppskill> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSkill(dataList));
	}

	@RequestMapping("/save-pro-certificate")
	public AppResponse saveProCertificate(@RequestBody List<HrProcertificate> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveProCertificate(dataList));
	}

	@RequestMapping("/save-app-edu")
	public AppResponse saveAppEdu(@RequestBody List<HrAppeduqual> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAppEdu(dataList));
	}

	@RequestMapping("/save-app-dual-charge")
	public AppResponse saveAppDualCharge(@RequestBody List<HrAppDualCharge> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAppDualCharge(dataList));
	}

	@RequestMapping("/save-app-lang")
	public AppResponse saveAppLang(@RequestBody List<HrApplang> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAppLang(dataList));
	}

	@RequestMapping("/save-training")
	public AppResponse saveTraining(@RequestBody List<HrTraining> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTraining(dataList));
	}

	@RequestMapping("/save-insurance")
	public AppResponse saveInsurance(@RequestBody List<HrInsurance> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveInsurance(dataList));
	}

	@RequestMapping("/save-term-condition")
	public AppResponse saveTerms(@RequestBody List<HrEmpTermsCondition> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTerms(dataList));
	}

	@RequestMapping("/save-emp-family")
	public AppResponse saveEmpFamily(@RequestBody List<HrEmpfamaly> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEmpFamily(dataList));
	}

	@RequestMapping("/remove-emp")
	public AppResponse delete(@RequestParam("EMP_NO") Long empNo) {
		return AppResponse.build(HttpStatus.OK).body(service.delete(empNo));
	}

	@RequestMapping("/save-edu-level")
	public AppResponse saveEduLavel(@RequestBody List<HrEdulevel> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEduLavel(dataList));
	}

	@RequestMapping("/save-edu-board")
	public AppResponse saveEduBoard(@RequestBody List<HrEduboard> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEduBoard(dataList));
	}

	@RequestMapping("/save-edu-institutes")
	public AppResponse saveEduinstitutes(@RequestBody List<HrEduinstitute> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEduinstitutes(dataList));
	}

	@RequestMapping("/save-edu-major")
	public AppResponse saveEdumajors(@RequestBody List<HrEdumajor> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEdumajors(dataList));
	}

	@RequestMapping("/save-edu-area")
	public AppResponse saveEduArea(@RequestBody List<HrEduarea> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEduArea(dataList));
	}

	@RequestMapping("/save-reporting")
	public AppResponse gsaveReporting(@RequestBody HrEmp data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveReporting(data));
	}

	@RequestMapping("/remove-emp-permanent")
	public AppResponse deleteEmp(@RequestParam("EMP_NO") Long empNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteEmpPermanent(empNo));
	}

	@RequestMapping("/remove-emp-image")
	public AppResponse deletePhoto(@RequestParam("EMP_NO") Long empNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deletePhoto(empNo));
	}

	@RequestMapping("/remove-emp-sign")
	public AppResponse deleteSign(@RequestParam("EMP_NO") Long empNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteSign(empNo));
	}
	
	@RequestMapping("/remove-emp-fingerprint")
	public AppResponse deleteFingerPrint(@RequestParam("EMP_NO") Long empNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteFingerPrint(empNo));
	}

	@RequestMapping("/remove-terms-condition")
	public AppResponse deleteTermCondition(@RequestParam("TERMS_CONDATION_NO") Long termCondition) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteTermCondition(termCondition));
	}

	@RequestMapping(value = "/update-emp-acc-by-excel", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	public AppResponse saveEmpFromExcel(@RequestParam("file") MultipartFile file) throws Exception {

		Map<String, Object> response = new HashMap<>();

		if (file.isEmpty()) {
			response.put("error", "You file not found or not valid. Please upload valid file");
			return AppResponse.build(HttpStatus.BAD_REQUEST).body(response);
		}

		List<Map<String, Object>> jsonData = uploadService.convertExcelToJson(file);

		return AppResponse.build(HttpStatus.OK).body(service.updateEmpByExcelData(jsonData));
	}
	
	@RequestMapping("/save-additional-info-bangla")
	public AppResponse saveAdditionalInfoBangla(@RequestBody List<AdditionalInfoBangla> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAdditionalInfoBangla(data));
	}
	
	@RequestMapping("/save-hr-edu-level")
	public AppResponse saveHrEduLevel(@RequestBody List<HrEdulevel> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEduLevel(data));
	}
	
	@RequestMapping("/save-hr-edu-area")
	public AppResponse saveHrEduArea(@RequestBody List<HrEduarea> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEduArea(data));
	}
	
	@RequestMapping("/save-hr-edu-major")
	public AppResponse saveHrEduMajor(@RequestBody List<HrEdumajor> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEduMajor(data));
	}
	
	@RequestMapping("/save-hr-edu-board")
	public AppResponse saveHrEduBoard(@RequestBody List<HrEduboard> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEduBoard(data));
	}
	
	@RequestMapping("/save-hr-edu-institute")
	public AppResponse saveHrEduInstitute(@RequestBody List<HrEduinstitute> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEduInstitute(data));
	}
	
	@RequestMapping("/save-hr-app-edu-qual")
	public AppResponse saveHrAppEduQual(@RequestBody List<HrAppeduqual> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrAppEduQual(data));
	}
	
	@RequestMapping("/save-hr-emp-additional-title")
	public AppResponse saveHrEmapAddTitle(@RequestBody List<Map<String, Object>> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrEmapAddTitle(data));
	}
	
	
}
