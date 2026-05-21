/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1003Dao;
import com.pridesyserp.hr.jpa.entity.HrAttnpol;
import com.pridesyserp.hr.jpa.entity.HrAttnpoldtl;
import com.pridesyserp.hr.jpa.entity.HrAttnpoldtladdi;
import com.pridesyserp.hr.jpa.entity.HrAttnpoldtllv;
import com.pridesyserp.hr.jpa.entity.HrCompensationRule;
import com.pridesyserp.hr.jpa.entity.HrDependElementpol;
import com.pridesyserp.hr.jpa.entity.HrElement;
import com.pridesyserp.hr.jpa.entity.HrHolidaySalPol;
import com.pridesyserp.hr.jpa.entity.HrJobtitleBillallow;
import com.pridesyserp.hr.jpa.entity.HrJobtitleShiftallow;
import com.pridesyserp.hr.jpa.entity.HrJobtitleSpallowded;
import com.pridesyserp.hr.jpa.entity.HrJobtitlepayroll;
import com.pridesyserp.hr.jpa.entity.HrLaterule;
import com.pridesyserp.hr.jpa.entity.HrLeavepayroll;
import com.pridesyserp.hr.jpa.entity.HrLoanadvrule;
import com.pridesyserp.hr.jpa.entity.HrOvertimepol;
import com.pridesyserp.hr.jpa.entity.HrPayscale;
import com.pridesyserp.hr.jpa.entity.HrPaystep;
import com.pridesyserp.hr.jpa.entity.HrPfrule;
import com.pridesyserp.hr.jpa.entity.HrPiecerateSetup;
import com.pridesyserp.hr.jpa.entity.HrPointbonuspol;
import com.pridesyserp.hr.jpa.entity.HrPointpol;
import com.pridesyserp.hr.jpa.entity.HrWfrule;
import com.pridesyserp.hr.jpa.entity.HrYearlypol;
import com.pridesyserp.hr.jpa.entity.SaWithholdtax;

import com.pridesyserp.hr.jpa.repo.HrAttnpolRepo;
import com.pridesyserp.hr.jpa.repo.HrAttnpoldtlRepo;
import com.pridesyserp.hr.jpa.repo.HrAttnpoldtladdiRepo;
import com.pridesyserp.hr.jpa.repo.HrAttnpoldtllvRepo;
import com.pridesyserp.hr.jpa.repo.HrCompensationCalcElementRepo;
import com.pridesyserp.hr.jpa.repo.HrCompensationRuleRepo;
import com.pridesyserp.hr.jpa.repo.HrDependElementpolRepo;
import com.pridesyserp.hr.jpa.repo.HrElementRepo;
import com.pridesyserp.hr.jpa.repo.HrHolidaySalPolRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitleBillallowRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitleShiftallowRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitleSpallowdedRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitlebasicRepo;
import com.pridesyserp.hr.jpa.repo.HrJobtitlepayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrLateruleRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavepayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavepayrolldtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvruleRepo;
import com.pridesyserp.hr.jpa.repo.HrOvertimepolRepo;
import com.pridesyserp.hr.jpa.repo.HrPayscaleRepo;
import com.pridesyserp.hr.jpa.repo.HrPaystepRepo;
import com.pridesyserp.hr.jpa.repo.HrPfruleRepo;
import com.pridesyserp.hr.jpa.repo.HrPiecerateSetupRepo;
import com.pridesyserp.hr.jpa.repo.HrPointbonuspolRepo;
import com.pridesyserp.hr.jpa.repo.HrPointpolRepo;
import com.pridesyserp.hr.jpa.repo.HrTaxpolicyRepo;
import com.pridesyserp.hr.jpa.repo.HrWfruleRepo;
import com.pridesyserp.hr.jpa.repo.HrYearlypolRepo;
import com.pridesyserp.hr.jpa.repo.HrYearlypoldtlRepo;
import com.pridesyserp.hr.jpa.repo.SaWithholdtaxRepo;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1003 Rules Setup
 */
@Service
public class HR1003Service {

	@Autowired
	AuthService auth;
	@Autowired
	HrElementRepo elementRepo;// Payroll Elements
	@Autowired
	HrPayscaleRepo payscaleRepo;// SECTION: PayScale
	@Autowired
	HrPaystepRepo paystepRepo;// SECTION: Step
	@Autowired
	HrJobtitlebasicRepo jobtitleBasicRepo;// SECTION: Payroll Setup (Basic Element)
	@Autowired
	HrJobtitlepayrollRepo jobtitlepayrollRepo;// SECTION: SECTION: Other Element

	@Autowired
	HrPfruleRepo pfRuleRepo;// Provident Fund Policy

	@Autowired
	HrWfruleRepo wfRuleRepo;// SECTION: Welfare Fund Policy

	@Autowired
	HrLoanadvruleRepo loanAdvRuleRepo;// SECTION: Loan Policy

	@Autowired
	HrPointpolRepo pontPolRepo; // SECTION: Point Policy

	@Autowired
	HrPointbonuspolRepo pointbonuspolRepo; // SECTION: Section1(W1 In 6)

	@Autowired
	HrOvertimepolRepo overtimepolRepo; // SECTION: Overtime Policy

	@Autowired
	HrLateruleRepo lateruleRepo; // Late Office Entry Fine Policy

	@Autowired
	HrAttnpolRepo attnpolRepo; // Attendance Bonus Policy

	@Autowired
	HrAttnpoldtlRepo attnpoldtlRepo; // SECTION: Policy Detail

	@Autowired
	HrLeavepayrollRepo leavepayrollRepo; // SECTION: Leave Salary Rule

	@Autowired
	HrLeavepayrolldtlRepo leavepayrolldtlRepo; // SECTION: Rule Detail

	@Autowired
	HrHolidaySalPolRepo holidaySalPolRepo; // SECTION:Windwo11 (Section1)

	@Autowired
	HrDependElementpolRepo dependElementpolRepo; // SECTION: Dependent Element Policy Setup)

	@Autowired
	HrJobtitleSpallowdedRepo jobtitleSpallowdedRepo; // SpecialAllowance&DeductionElement
	@Autowired
	HrJobtitleShiftallowRepo jobtitleShiftallowRepo; // SECTION: SpecialAllowance&DeductionElement

	@Autowired
	HrJobtitleBillallowRepo jobtitleBillallowRepo; // , SECTION: Shift Allowance(Window15)

	@Autowired
	HrCompensationRuleRepo compensationRuleRepo; // SECTION: Compensation

	@Autowired
	HrCompensationCalcElementRepo compensationCalcElementRepo; // , SECTION: Addition

	@Autowired
	HrPiecerateSetupRepo piecerateSetupRepo; // SECTION: Piecerate Config
	@Autowired
	HrTaxpolicyRepo taxpolicyRepo; // SECTION: Taxpolicy Formula
	@Autowired
	SaWithholdtaxRepo saWithholdtaxRepo;
	@Autowired
	HrYearlypolRepo hrYearlypolRepo;
	@Autowired
	HrYearlypoldtlRepo hrYearlypoldtlRepo;
	@Autowired
	HrAttnpoldtladdiRepo hrAttnpoldtladdiRepo;

	@Autowired
	ModelService modelService;
	@Autowired
	SpRepo spRepo;

	@Autowired
	HR1003Dao dao;
	
	
	@Autowired
	HrAttnpoldtllvRepo hrAttnpoldtllvRepo;
	
	@Autowired
	private CommonService commonService;

	@Transactional
	// HrElementRepo elementRepo;//Payroll Elements
	public List<HrElement> savePayrollElement(List<HrElement> master) {

		return modelService.saveDtls(elementRepo, master);
	}

	@Transactional
	// HrPayscaleRepo payscaleRepo;//SECTION: PayScale
	// HrJobtitlepayrollRepo jobtitlepayrollRepo;//SECTION: SECTION: Other Element
	public HrPayscale saveHrPayscale(HrPayscale master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(payscaleRepo, master);
		if (master.JOBTITLE_BASIC.SQL_STATE > 0) {

			if (master.JOBTITLE_BASIC.isInsert()) {
				master.JOBTITLE_BASIC.SCALE_NO = master.pickNo();
			}

			modelService.bindAccessInfoWithNoWhenInsert(master.JOBTITLE_BASIC);
			master.JOBTITLE_BASIC = modelService.save(jobtitleBasicRepo, master.JOBTITLE_BASIC);

		}

		if (master.JOBTITLE_PAY_ROLL_LIST != null) {

			master.JOBTITLE_PAY_ROLL_LIST = modelService.saveDtls(jobtitlepayrollRepo, master,
					master.JOBTITLE_PAY_ROLL_LIST);
		}

		return master;
	}

	@Transactional
	public boolean deleteHrPayscale(Long scaleNo) {
		jobtitleBasicRepo.delete(scaleNo);
		jobtitlepayrollRepo.delete(scaleNo);
		payscaleRepo.deleteById(scaleNo);
		return true;
		// SHIFT_NO
	}

	// HrYearlypolRepo hrYearlypolRepo;

	@Transactional
	public HrYearlypol saveYearlyPol(HrYearlypol master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(hrYearlypolRepo, master);

		if (master.DTL_LIST != null) {
			master.DTL_LIST = modelService.saveDtls(hrYearlypoldtlRepo, master, master.DTL_LIST);
		}

		return master;
	}

	@Transactional
	public boolean deleteYearlyPol(Long yearlyPolNo) {
		hrYearlypoldtlRepo.delete(yearlyPolNo);
		hrYearlypolRepo.deleteById(yearlyPolNo);
		return true;
		// YEARLYPOL_NO
	}

	// HrPaystepRepo paystepRepo;//SECTION: Step
	public List<HrPaystep> savePayStep(List<HrPaystep> masterList) {

		return modelService.saveDtls(paystepRepo, masterList);
	}

//HrTaxpolicyRepo taxpolicyRepo; //SECTION: Taxpolicy Formula

	@Transactional
	public SaWithholdtax saveTaxPolicy(SaWithholdtax master) {

		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(saWithholdtaxRepo, master);

		if (master.TAX_POLICY_LIST != null) {
			master.TAX_POLICY_LIST = modelService.saveDtls(taxpolicyRepo, master, master.TAX_POLICY_LIST);
		}

		return master;

	}

	@Transactional
	public boolean deleteTaxPolicy(Long polNo) {
		taxpolicyRepo.delete(polNo);
		saWithholdtaxRepo.deleteById(polNo);
		return true;
		// POL_NO
	}

//    
	@Transactional
	// HrPfruleRepo pfRuleRepo;//Provident Fund Policy
	public List<HrPfrule> savePfRule(List<HrPfrule> masterList) {

		return modelService.saveDtls(pfRuleRepo, masterList);
	}

	@Transactional
	// HrWfruleRepo wfRuleRepo;//SECTION: Welfare Fund Policy
	public List<HrWfrule> saveWfRule(List<HrWfrule> masterList) {

		return modelService.saveDtls(wfRuleRepo, masterList);
	}

	@Transactional
	// HrLoanadvrule loanAdvRuleRepo;//SECTION: Loan Policy
	public List<HrLoanadvrule> saveLoanAdvRule(List<HrLoanadvrule> masterList) {

		return modelService.saveDtls(loanAdvRuleRepo, masterList);
	}

	@Transactional
	// HrPointpolRepo pontPolRepo; //SECTION: Point Policy
	public List<HrPointpol> savePointPolicy(List<HrPointpol> masterList) {

		return modelService.saveDtls(pontPolRepo, masterList);
	}

	@Transactional
	// HrPointbonuspolRepo pointbonuspolRepo; //SECTION: Section1(W1 In 6)
	public List<HrPointbonuspol> savePointBonus(List<HrPointbonuspol> masterList) {

		return modelService.saveDtls(pointbonuspolRepo, masterList);
	}

	@Transactional
	// HrOvertimepolRepo overtimepolRepo; //SECTION: Overtime Policy
	public List<HrOvertimepol> saveOtPolicy(List<HrOvertimepol> masterList) {

		return modelService.saveDtls(overtimepolRepo, masterList);
	}

	@Transactional
	// HrLateruleRepo lateruleRepo; //Late Office Entry Fine Policy
	public List<HrLaterule> saveLateEntryFinePolicy(List<HrLaterule> masterList) {

		return modelService.saveDtls(lateruleRepo, masterList);
	}

	@Transactional
	// HrAttnpolRepo attnpolRepo; //Attendance Bonus Policy
	public List<HrAttnpol> saveAttnPolicy(List<HrAttnpol> masterList) {

		return modelService.saveDtls(attnpolRepo, masterList);
	}

	// HrAttnpolRepo attnpolRepo; //Attendance Bonus Policy
	// HrAttnpoldtlRepo attnpoldtlRepo; //SECTION: Policy Detail
	@Transactional
	public HrAttnpol saveAttnPolicy(HrAttnpol master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(attnpolRepo, master);
		if (!master.ATTN_POL_DTL.isEmpty()) {
			master.ATTN_POL_DTL = modelService.saveDtls(attnpoldtlRepo, master, master.ATTN_POL_DTL);
		}
		return master;
	}

	@Transactional
	public List<HrAttnpoldtl> saveAttnPolicydtl(List<HrAttnpoldtl> masterList) {

		return modelService.saveDtls(attnpoldtlRepo, masterList);
	}

	@Transactional
	public boolean deleteAttnPolicy(Long attnPolicyNo) {
		attnpoldtlRepo.delete(attnPolicyNo);
		attnpolRepo.deleteById(attnPolicyNo);
		return true;
		// SHIFT_NO
	}

	// HrLeavepayrollRepo leavepayrollRepo; //SECTION: Leave Salary Rule
	// HrLeavepayrolldtlRepo leavepayrolldtlRepo; //SECTION: Rule Detail
	@Transactional
	public HrLeavepayroll saveLeavePayRoll(HrLeavepayroll master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(leavepayrollRepo, master);
		if (!master.LEAVE_PAY_ROLL_DTL.isEmpty()) {
			master.LEAVE_PAY_ROLL_DTL = modelService.saveDtls(leavepayrolldtlRepo, master, master.LEAVE_PAY_ROLL_DTL);
		}
		return master;
	}

	@Transactional
	public boolean deleteLeavePayRoll(Long leavePayrollNo) {
		leavepayrolldtlRepo.delete(leavePayrollNo);

		leavepayrollRepo.deleteById(leavePayrollNo);
		return true;
		// LEAVEPAYROLL_NO
	}
//delete korboo

	// HrHolidaySalPolRepo holidaySalPolRepo; //SECTION:Windwo11 (Section1)
	@Transactional
	public List<HrHolidaySalPol> saveHolidaySalpolicy(List<HrHolidaySalPol> masterList) {

		return modelService.saveDtls(holidaySalPolRepo, masterList);
	}

	// HrDependElementpolRepo dependElementpolRepo; //SECTION: Dependent Element
	// Policy Setup)
	@Transactional
	public List<HrDependElementpol> saveElementDependentPolicy(List<HrDependElementpol> masterList) {

		return modelService.saveDtls(dependElementpolRepo, masterList);
	}

	// HrJobtitleSpallowdedRepo jobtitleSpallowdedRepo;
	// //SpecialAllowance&DeductionElement
	@Transactional
	public List<HrJobtitleSpallowded> saveSpecialAllownceDedaction(List<HrJobtitleSpallowded> masterList) {

		return modelService.saveDtls(jobtitleSpallowdedRepo, masterList);
	}

	// HrJobtitleBillallowRepo jobtitleBillallowRepo; //, SECTION: Shift
	// Allowance(Window15)
	@Transactional
	public List<HrJobtitleShiftallow> saveShiftAllownce(List<HrJobtitleShiftallow> masterList) {

		return modelService.saveDtls(jobtitleShiftallowRepo, masterList);
	}

	@Transactional
	public List<HrJobtitleBillallow> saveBillAllownce(List<HrJobtitleBillallow> masterList) {

		return modelService.saveDtls(jobtitleBillallowRepo, masterList);
	}

	// HrCompensationRuleRepo compensationRuleRepo; //SECTION: Compensation
	// HrCompensationCalcElementRepo compensationCalcElementRepo; //, SECTION:
	// Addition
	@Transactional
	public HrCompensationRule saveCompensation(HrCompensationRule master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		master = modelService.save(compensationRuleRepo, master);
		// if (!master.DTL_LIST_ADDITION.isEmpty())
		if (master.DTL_LIST_ADDITION != null) {
			master.DTL_LIST_ADDITION = modelService.saveDtls(compensationCalcElementRepo, master,
					master.DTL_LIST_ADDITION);
		}

		// if (!master.DTL_LIST_DEDADCTION.isEmpty())
		if (master.DTL_LIST_DEDADCTION != null) {
			master.DTL_LIST_DEDADCTION = modelService.saveDtls(compensationCalcElementRepo, master,
					master.DTL_LIST_DEDADCTION);
		}
		return master;
	}

	@Transactional
	public HrJobtitlepayroll savetest(HrJobtitlepayroll master) {
		modelService.bindAccessInfoWithNoWhenInsert(master);
		Long DtapkNo = master.pickNo();
		master = modelService.save(jobtitlepayrollRepo, master);
		return master;
	}

	@Transactional
	public boolean deleteCompensation(Long compRuleNo) {
		compensationCalcElementRepo.delete(compRuleNo);

		compensationRuleRepo.deleteById(compRuleNo);
		return true;
		// COMPRULE_NO
	}

	// HrPiecerateSetupRepo piecerateSetupRepo; //SECTION: Piecerate Config
	@Transactional
	public List<HrPiecerateSetup> savePiecerateConfig(List<HrPiecerateSetup> master) {

		return modelService.saveDtls(piecerateSetupRepo, master);
	}

	@Transactional
	// HrAttnpoldtladdiRepo hrAttnpoldtladdiRepo;//ATTNPOLDTLADDI
	public List<HrAttnpoldtladdi> saveAttnPolAddl(List<HrAttnpoldtladdi> master) {

		return modelService.saveDtls(hrAttnpoldtladdiRepo, master);
	}

	@Transactional
	public Map processRuleSetup(String tableName, String jobTitleListNo, Long jobTitleNo) {

		Map result = dao.processRuleSetup(tableName, jobTitleListNo, jobTitleNo);

		return result;

	}

	@Transactional
	public AppResponse saveOvertimePol(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, HrOvertimepol.class);

		ObjectMapper objectMapper = new ObjectMapper();
		HrOvertimepol master = objectMapper.convertValue(masterData, HrOvertimepol.class);

		if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrOvertimepol.class, masterData);
			message = "Data Updated";
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}

	@Transactional
	public AppResponse saveAttnPolDtlLv(Map<String, Object> request) {
		String message = null;
		Map<String, Object> masterData = modelService.filterByEntity(request, HrAttnpoldtllv.class);

		ObjectMapper objectMapper = new ObjectMapper();
		HrAttnpoldtllv master = objectMapper.convertValue(masterData, HrAttnpoldtllv.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(hrAttnpoldtllvRepo, master);

			request.put(commonService.getPkName(HrAttnpoldtllv.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			message = "Data Inserted";
		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), HrAttnpoldtllv.class, masterData);
			message = "Data Updated";
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			hrAttnpoldtllvRepo.deleteById(master.ATTNPOLDTLLV_NO);
			message = "Data Deleted";
			request = null;
		}

		return AppResponse.build(HttpStatus.OK).body(request).message(message);
	}
	}

