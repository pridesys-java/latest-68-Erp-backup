/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1016Dao;
import com.pridesyserp.hr.dto.HR1016Dto;
import com.pridesyserp.hr.jpa.entity.HrEmpfixedelement;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtl;
import com.pridesyserp.hr.jpa.entity.HrEmppfrule;
import com.pridesyserp.hr.jpa.entity.HrPayrollPerception;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitEmp;
import com.pridesyserp.hr.jpa.repo.HrEmpfixedelementRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppayrolldtlRepo;
import com.pridesyserp.hr.jpa.repo.HrEmppfruleRepo;
import com.pridesyserp.hr.jpa.repo.HrPayrollPerceptionRepo;
import com.pridesyserp.hr.jpa.repo.HrSalBenefitEmpRepo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1016 Employee Wise Payroll
 */
@Service
public class HR1016Service {

	@Autowired
	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	HrEmppayrollRepo masterRepo;

	@Autowired
	HrEmppayrolldtlRepo dtlRepo;

	@Autowired
	HrEmpfixedelementRepo empFixedelementRepo;

	@Autowired
	HrPayrollPerceptionRepo hrPayrollPerceptionRepo;

	@Autowired
	HrSalBenefitEmpRepo hrSalBenefitEmpRepo;

//    @Autowired
//    HrSalBenefitMstRepo hrSalBenefitMstRepo;

	@Autowired
	HrEmppfruleRepo empPfruleRepo;

//    @Autowired
//    SpRepo spRepo;
	@Autowired
	HR1016Dao dao;

	@Transactional
	public HrEmppayroll saveEmpPayRoll(HrEmppayroll master) {
		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
		}
		master = modelService.save(masterRepo, master);

		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
			dao.updateBasicAmount(master.BASIC, master.CASH_AMT_DTL, master.CASH_RATIO_DTL, master.CHEQUE_AMT_DTL,
					master.CHEQUE_RATIO_DTL, master.EMPPAYROLL_NO);
		}

		return master;
	}

	@Transactional
	public List<HrEmppayrolldtl> saveEmpPayrollDtl(List<HrEmppayrolldtl> masterList) {

		return modelService.saveDtls(dtlRepo, masterList);
	}

	@Transactional
	public boolean delete(Long empPayrollNo) {
		dtlRepo.delete(empPayrollNo);
		masterRepo.deleteById(empPayrollNo);
		return true;
		// EMPPAYROLL_NO
	}

	@Transactional
	public List<HrEmpfixedelement> saveEmpFixedElement(List<HrEmpfixedelement> masterList) {

		return modelService.saveDtls(empFixedelementRepo, masterList);
	}

	@Transactional
	public List<HrEmppfrule> saveEmpPfRule(List<HrEmppfrule> masterList) {

		return modelService.saveDtls(empPfruleRepo, masterList);
	}

	@Transactional
	public HrPayrollPerception saveHrPayrollPerception(HrPayrollPerception data) {

		return modelService.save(hrPayrollPerceptionRepo, data);
	}

	@Transactional
	public List<HrSalBenefitEmp> saveSalaryBenefit(List<HrSalBenefitEmp> data) {
		return modelService.saveDtls(hrSalBenefitEmpRepo, data);
	}

	@Transactional
	public Map<String, Object> processPayrollSetup(List<HR1016Dto> masterList) {

		Map<String, Object> returnObjectList = new HashMap<String, Object>();
		List<HR1016Dto> savedIdsList = new ArrayList<>();
		List<String> failedIdsList = new ArrayList<>();

		for (int i = 0; i < masterList.size(); i++) {
			HR1016Dto data = masterList.get(i);
			Map result = dao.processPayrollSetup(data);

			if (result != null) {
				masterList.get(i).P_MSG = result.get("P_MSG").toString();
				if (result.get("P_OUT_CODE").equals("001")) {
					savedIdsList.add(data);
				} else if (result.get("P_OUT_CODE").equals("000")) {
					failedIdsList.add(data.EMP_NAME_ID);
				}
			}
		}
		String failedIds = String.join(",", failedIdsList);

		returnObjectList.put("successEmployeeList", savedIdsList);
		returnObjectList.put("failedEmployeeList", failedIds);

		return returnObjectList;

	}

	@Transactional
	public List<HrEmppayroll> getActualAmt(List<HrEmppayroll> masterList) {

		masterList = dao.getActualAmt(masterList);

		return masterList;

	}

	@Transactional
	public List<HR1016Dto> processEmpPayrollUpdate(List<HR1016Dto> masterList) {

		masterList = dao.processEmpPayrollUpdate(masterList);

		return masterList;

	}

	@Transactional
	public List<HR1016Dto> processEmpPayrollDtlUpdate(List<HR1016Dto> masterList) {

		masterList = dao.processEmpPayrollDtlUpdate(masterList);

		return masterList;

	}

	@Transactional
	public List<HR1016Dto> SalaryBenefit(List<HR1016Dto> masterList) {
		for (HR1016Dto data : masterList) {
			Map result = dao.SalaryBenefit(data);
			data.P_OUT_CODE = result.get("P_OUT_CODE").toString();
			data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
		}
		return masterList;

	}

	@Transactional
	public List<HR1016Dto> SalaryBenefitRemove(List<HR1016Dto> masterList) {
		for (HR1016Dto data : masterList) {
			Map result = dao.SalaryBenefit(data);
			data.P_OUT_CODE = result.get("P_OUT_CODE").toString();
			data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
		}
		return masterList;

	}

}
