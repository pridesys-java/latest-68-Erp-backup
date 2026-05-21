/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttnpol;
import com.pridesyserp.hr.jpa.entity.HrAttnpoldtl;
import com.pridesyserp.hr.jpa.entity.HrAttnpoldtladdi;
import com.pridesyserp.hr.jpa.entity.HrCompensationRule;
import com.pridesyserp.hr.jpa.entity.HrDependElementpol;
import com.pridesyserp.hr.jpa.entity.HrElement;
import com.pridesyserp.hr.jpa.entity.HrHolidaySalPol;
import com.pridesyserp.hr.jpa.entity.HrJobtitleBillallow;
import com.pridesyserp.hr.jpa.entity.HrJobtitleShiftallow;
import com.pridesyserp.hr.jpa.entity.HrJobtitleSpallowded;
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
import com.pridesyserp.hr.service.HR1003Service;
import com.pridesyserp.hr.jpa.entity.SaWithholdtax;
import java.util.List;
import java.util.Map;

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
 * HR_1003 Rules Setup
 */
@RestController(value = "Hr1003Controller")
@RequestMapping(value = { "/hr/hr1003" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class Hr1003Controller extends BaseController {

	@Autowired
	HR1003Service service;

	@RequestMapping("/save-pay-roll-element")
	public AppResponse savePayrollElement(@RequestBody List<HrElement> dataList) {
		try {
			return AppResponse.build(HttpStatus.OK).body(service.savePayrollElement(dataList));
		} catch (Exception e) {
			return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@RequestMapping("/save-pay-scale")
	public AppResponse saveHrPayscale(@RequestBody HrPayscale data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHrPayscale(data));
	}

	@RequestMapping("/remove-pay-scale")
	public AppResponse deleteHrPayscale(@RequestParam("SCALE_NO") Long scaleNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteHrPayscale(scaleNo));
	}

	@RequestMapping("/save-pay-step")
	public AppResponse savePayStep(@RequestBody List<HrPaystep> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePayStep(dataList));
	}

	@RequestMapping("/save-tax-policy")
	public AppResponse saveTaxPolicy(@RequestBody SaWithholdtax dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveTaxPolicy(dataList));
	}

	@RequestMapping("/remove-tax-policy")
	public AppResponse deleteTaxPolicy(@RequestParam("POL_NO") Long polNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteTaxPolicy(polNo));
	}
	// POL_NO

	@RequestMapping("/save-pf-rule")
	public AppResponse savePfRule(@RequestBody List<HrPfrule> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePfRule(dataList));
	}

	@RequestMapping("/save-wf-rule")
	public AppResponse saveWfRule(@RequestBody List<HrWfrule> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveWfRule(dataList));
	}

	@RequestMapping("/save-point-policy")
	public AppResponse savePointPolicy(@RequestBody List<HrPointpol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePointPolicy(dataList));
	}

	@RequestMapping("/save-bonus-point-policy")
	public AppResponse savePointBonus(@RequestBody List<HrPointbonuspol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePointBonus(dataList));
	}

	@RequestMapping("/save-ot-policy")
	public AppResponse saveOtPolicy(@RequestBody List<HrOvertimepol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOtPolicy(dataList));
	}

	@RequestMapping("/save-late-entry-policy")
	public AppResponse saveLateEntryFinePolicy(@RequestBody List<HrLaterule> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLateEntryFinePolicy(dataList));
	}

	@RequestMapping("/save-attendence-bonus-policy")
	public AppResponse saveHrPayscale(@RequestBody HrAttnpol data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAttnPolicy(data));
	}

	@RequestMapping("/save-attendence-bonus-policy-dtl")
	public AppResponse saveAttnPolicydtl(@RequestBody List<HrAttnpoldtl> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAttnPolicydtl(dataList));
	}

	@RequestMapping("/remove-attendence-bonus")
	public AppResponse delete(@RequestParam("ATTNPOL_NO") Long attnPolicyNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteAttnPolicy(attnPolicyNo));
	}

	@RequestMapping("/save-leave-pay-roll")
	public AppResponse saveLeavePayRoll(@RequestBody HrLeavepayroll data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLeavePayRoll(data));
	}

	@RequestMapping("/remove-leave-pay-roll")
	public AppResponse deleteLeavePayRoll(@RequestParam("LEAVEPAYROLL_NO") Long leavePayrullNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteLeavePayRoll(leavePayrullNo));
	}

	@RequestMapping("/save-loan-adv-rule")
	public AppResponse saveLoanAdvRule(@RequestBody List<HrLoanadvrule> data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveLoanAdvRule(data));
	}

	@RequestMapping("/process-rules-set-up")
	public AppResponse processRuleSetup(@RequestParam("TABLE_NAME") String tblName,
			@RequestParam("JOB_TITLE_LIST_NO") String jobTitleListNo, @RequestParam("JOB_TITLE_NO") Long jobTitleNo) {
		return AppResponse.build(HttpStatus.OK).body(service.processRuleSetup(tblName, jobTitleListNo, jobTitleNo));
	}

	@RequestMapping("/save-element-dependent-policy")

	public AppResponse saveElementDependentPolicy(@RequestBody List<HrDependElementpol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveElementDependentPolicy(dataList));
	}

	@RequestMapping("/save-special-allownce-dedaction")

	public AppResponse saveSpecialAllownceDedaction(@RequestBody List<HrJobtitleSpallowded> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveSpecialAllownceDedaction(dataList));
	}

	@RequestMapping("/save-holiday-policy")
	public AppResponse saveHolidaySalpolicy(@RequestBody List<HrHolidaySalPol> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHolidaySalpolicy(dataList));
	}

	@RequestMapping("/save-shift-allownce")
	public AppResponse saveShiftAllownce(@RequestBody List<HrJobtitleShiftallow> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveShiftAllownce(dataList));
	}

	@RequestMapping("/save-bill-allownce")
	public AppResponse savebillAllownce(@RequestBody List<HrJobtitleBillallow> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBillAllownce(dataList));
	}

	@RequestMapping("/save-yearly-policy")
	public AppResponse saveYearlyPol(@RequestBody HrYearlypol data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveYearlyPol(data));
	}

	@RequestMapping("/remove-yearly-policy")
	public AppResponse deleteYearlyPol(@RequestParam("YEARLYPOL_NO") Long yearlyPol) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteYearlyPol(yearlyPol));
	}

	@RequestMapping("/save-compensation-rule")
	public AppResponse saveCompensation(@RequestBody HrCompensationRule data) {
		return AppResponse.build(HttpStatus.OK).body(service.saveCompensation(data));
	}

	@RequestMapping("/remove-compensation")
	public AppResponse deleteCompensation(@RequestParam("COMPRULE_NO") Long compRuleNo) {
		return AppResponse.build(HttpStatus.OK).body(service.deleteCompensation(compRuleNo));
	}

	@RequestMapping("/save-piecerate-config")
	public AppResponse savePiecerateConfig(@RequestBody List<HrPiecerateSetup> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePiecerateConfig(dataList));
	}

	@RequestMapping("/save-attn-pol-addi")
	public AppResponse saveAttnPolAddl(@RequestBody List<HrAttnpoldtladdi> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAttnPolAddl(dataList));
	}

	@RequestMapping("/save-overtime-pol")
	public AppResponse saveOvertimePol(@RequestBody Map<String, Object> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveOvertimePol(dataList));
	}

	@RequestMapping("/save-attn-poldtl-lv")
	public AppResponse saveAttnPolDtlLv(@RequestBody  Map<String, Object> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAttnPolDtlLv(dataList));
	}
}
