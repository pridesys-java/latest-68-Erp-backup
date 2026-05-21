/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.repo.HrEmpRepo;
import com.pridesyserp.hr.service.HR1002Service;
import com.pridesyserp.hr.service.HR1011Service;
import com.pridesyserp.hr.service.HR1276Service;
import com.pridesyserp.hr.service.hrUploadService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

/**
 *
 * @author LENOVO
 */
@RestController(value = "HrUploadController")
@RequestMapping(value = { "/hr/hrupload" }, method = RequestMethod.POST)
public class HrUploadController extends BaseController {

	@Autowired
	private hrUploadService service;

	@Autowired
	HR1276Service hr1276Service;

	@Autowired
	HR1011Service hr1011Service;

	@Autowired
	HR1002Service hr1002Service;

	@Autowired
	HrEmpRepo hrEmpRepo;

	@RequestMapping("/upload-file")
	public AppResponse upload(@RequestParam("file") MultipartFile file) throws Exception {
//        service.upload(file);
		String FileName = service.upload(file);
		return AppResponse.build(HttpStatus.OK).body(FileName);
	}

	@RequestMapping("/upload-file2")
	public AppResponse procDelete(@RequestParam("file") MultipartFile file,
			@RequestParam("FILE_PATH") String filePath) {
		String FileName = service.upload2(file, filePath);
		return AppResponse.build(HttpStatus.OK).body(FileName);

	}

	@RequestMapping("/applicant-mark-file-upload-temp")
	public AppResponse readFileAndSaveTempData(@RequestParam("excel_file") MultipartFile excFile,
			@RequestParam("interview_no") Long interviewNo) {
		try {
			return AppResponse.build(HttpStatus.OK).body(hr1276Service.readFileAndSaveTempData(excFile, interviewNo));
		} catch (Exception ex) {
			Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@RequestMapping("/final-selection-file-upload")
	public AppResponse readFileAndUploadFinalSelection(@RequestParam("excel_file") MultipartFile excFile,
			@RequestParam("interview_no") Long interviewNo) {
		try {
			return AppResponse.build(HttpStatus.OK)
					.body(hr1276Service.readFinalSelectionFileAndSaveTempData(excFile, interviewNo));

		} catch (Exception ex) {
			Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, ex);
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}


}
