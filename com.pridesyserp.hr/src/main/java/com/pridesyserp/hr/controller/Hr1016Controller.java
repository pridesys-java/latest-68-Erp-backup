/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1016Dto;
import com.pridesyserp.hr.jpa.entity.HrEmpfixedelement;
import com.pridesyserp.hr.jpa.entity.HrEmppayroll;
import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtl;
import com.pridesyserp.hr.jpa.entity.HrEmppfrule;
import com.pridesyserp.hr.jpa.entity.HrPayrollPerception;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitEmp;
import com.pridesyserp.hr.service.HR1016Service;
import java.util.List;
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
 * HR_1016 Employee Wise Payroll
 */
@RestController(value = "Hr1016Controller")
@RequestMapping(value = {"/hr/hr1016"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1016Controller extends BaseController {

    @Autowired
    HR1016Service service;

    @RequestMapping("/save-emp-pay-roll")
    public AppResponse save(@RequestBody HrEmppayroll data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEmpPayRoll(data));
    }
    
     @RequestMapping("/remove-pay-roll")
    public AppResponse delete(@RequestParam("EMPPAYROLL_NO") Long payRollNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(payRollNo));
    }

    @RequestMapping("/save-emp-pay-roll-dtl")
    public AppResponse saveEmpPayrollDtl(@RequestBody List<HrEmppayrolldtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEmpPayrollDtl(dataList));
    }
    
    @RequestMapping("/save-emp-pf-rule")
    public AppResponse savePfRule(@RequestBody List<HrEmppfrule> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEmpPfRule(dataList));
    }

    @RequestMapping("/save-emp-fixed-element")
    public AppResponse saveEmpFixed(@RequestBody List<HrEmpfixedelement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEmpFixedElement(dataList));
    }
    
    @RequestMapping("/save-payroll-perception")
    public AppResponse saveHrPayrollPerception(@RequestBody HrPayrollPerception data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveHrPayrollPerception(data));
    }
    
    @RequestMapping("/save-salary-benefit")
    public AppResponse saveSalaryBenefit(@RequestBody List<HrSalBenefitEmp> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSalaryBenefit(data));
    }

    @RequestMapping("/process-payroll-set-up")
    public AppResponse processPayrollSetup(@RequestBody List<HR1016Dto> masterList) {
        return AppResponse.build(HttpStatus.OK).body(service.processPayrollSetup(masterList));
    }

    @RequestMapping("/get-emp-pf-rule")
    public AppResponse getActualAmt(@RequestBody List<HrEmppayroll> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.getActualAmt(dataList));
    }

    //OK button business
    @RequestMapping("/process-emp-payroll-update")
    public AppResponse processEmpPayrollUpdate(@RequestBody List<HR1016Dto> masterList) {
        return AppResponse.build(HttpStatus.OK).body(service.processEmpPayrollUpdate(masterList));
    }
    
    @RequestMapping("/process-emp-payrolldtl-update")
    public AppResponse processEmpPayrollDtlUpdate(@RequestBody List<HR1016Dto> masterList) {
        return AppResponse.build(HttpStatus.OK).body(service.processEmpPayrollDtlUpdate(masterList));
    }

    @RequestMapping("/sal-benefit-emp")
    public AppResponse SalaryBenefit(@RequestBody List<HR1016Dto> masterList) {
        return AppResponse.build(HttpStatus.OK).body(service.SalaryBenefit(masterList));
    }
    
    @RequestMapping("/sal-benefit-emp-remove")
    public AppResponse SalaryBenefitRemove(@RequestBody List<HR1016Dto> masterList) {
        return AppResponse.build(HttpStatus.OK).body(service.SalaryBenefitRemove(masterList));
    }
//    @RequestMapping("/remove-allowance-deduction")
//    public AppResponse delete(@RequestParam("SPALLDED_NO") Long spallededNo) {
//        return AppResponse.build(HttpStatus.OK).body(service.delete(spallededNo));
//    }SalaryBenefitRemove
}
