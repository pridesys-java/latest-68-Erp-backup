/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1331Dao;
import com.pridesyserp.hr.dto.HR1013Dto;
import com.pridesyserp.hr.jpa.entity.HrFsBillPayment;
import com.pridesyserp.hr.jpa.entity.HrFstran;
import com.pridesyserp.hr.jpa.entity.HrFstrandtl;
import com.pridesyserp.hr.jpa.entity.HrFstrnSalaryDue;
import com.pridesyserp.hr.jpa.repo.HrFsBillPaymentRepo;
import com.pridesyserp.hr.jpa.repo.HrFstranRepo;
import com.pridesyserp.hr.jpa.repo.HrFstranSalaryDueRepo;
import com.pridesyserp.hr.jpa.repo.HrFstrandtlRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 *
 * Final Settlement Statement
 * this form is copied from hr1046
 */
@Service
@RequiredArgsConstructor
public class HR1331Service {

	private final AuthService auth;
	private final ModelService modelService;
	private final HrFstranRepo masterRepo;
	private final HrFstrandtlRepo hrFstrandtlRepo;
	private final HrFstranSalaryDueRepo hrFstranSlryDueRepo;
	private final HR1331Dao dao;
	private final HrFsBillPaymentRepo billPaymentRepo;
	@Autowired
	private CommonService commonService;

	@Transactional
	public List<Map<String, Object>> saveFsTran(List<Map<String, Object>> requestList) {

		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> request : requestList) {

			Map<String, Object> masterData = modelService.filterByEntity(request, HrFstran.class);
			HrFstran master = objectMapper.convertValue(masterData, HrFstran.class);

			if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

				master = modelService.bindAccessInfoWithNoWhenInsert(master);
				master = modelService.save(masterRepo, master);
				dao.postInsertFstran1331(master);

				request.put(commonService.getPkName(HrFstran.class), master.pickNo());
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrFstran.class, masterData);
			}

			if (request.get("HR_FSTRANDTL") != null) {

				List<Map<String, Object>> dtlList =
						modelService.saveDtl(
								hrFstrandtlRepo,
								master,
								(List<Map<String, Object>>) request.get("HR_FSTRANDTL"),
								HrFstrandtl.class
						);

				request.put("HR_FSTRANDTL", dtlList);
			}
			if (request.get("HR_FSTRAN_SALARY_DUE") != null) {

				List<Map<String, Object>> dtlList =
						modelService.saveDtl(
								hrFstranSlryDueRepo,
								master,
								(List<Map<String, Object>>) request.get("HR_FSTRAN_SALARY_DUE"),
								HrFstrnSalaryDue.class
						);

				request.put("HR_FSTRAN_SALARY_DUE", dtlList);
			}

			if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
				masterRepo.deleteById(master.pickNo());
				masterRepo.updateHrEmp(master.FS_FOR, master.ACTIVE_STAT);
			}
		}

		return requestList;
	}

	@Transactional
	public void saveFsTran(HrFstran master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(masterRepo, master);
		masterRepo.updateHrEmp(master.EMP_NO, master.ACTIVE_STAT);
	}

	// @Transactional
	public HR1013Dto saveLeaveTran(HR1013Dto data) {

		data.SS_CREATOR = auth.getUserNo();
		data.SS_OG_NO = auth.getCompanyNo();
		data.SS_MODIFIER = auth.getUserNo();
		data.COMPANY_NO = auth.getCompanyNo();
		data.SS_CREATED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault())
				.format(new java.util.Date());
		data.SS_MODIFIED_ON = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss", Locale.getDefault())
				.format(new java.util.Date());

		//data = dao.saveFstran(data);
		masterRepo.updateHrEmp(data.EMP_NO, data.ACTIVE_STAT);
		return data;
	}

	@Transactional
	public List<HR1013Dto> saveFsTran1(List<HR1013Dto> data) {

		for (HR1013Dto hrFstran : data) {

			this.saveLeaveTran(hrFstran);

		}

		return data;

	}

	@Transactional
	public List<Map<String, Object>> saveBillPayment(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(billPaymentRepo, request,
				HrFsBillPayment.class);
		return response;
	}

}
