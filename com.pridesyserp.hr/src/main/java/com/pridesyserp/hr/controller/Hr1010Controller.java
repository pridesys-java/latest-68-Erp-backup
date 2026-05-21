/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;

import com.pridesyserp.hr.jpa.entity.HrLeave;
import com.pridesyserp.hr.jpa.entity.HrLeaveAdvPriority;
import com.pridesyserp.hr.jpa.entity.HrLeavePrevSal;
import com.pridesyserp.hr.jpa.entity.HrLeaveSalaryElement;
import com.pridesyserp.hr.jpa.entity.HrLeavepol;

import com.pridesyserp.hr.service.HR1010Service;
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
 * HR_1010 Policies
 */
@RestController(value = "Hr1010Controller")
@RequestMapping(value = {"/hr/hr1010"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1010Controller extends BaseController {

    @Autowired
    HR1010Service service;

    @RequestMapping("/save-leave")
    public AppResponse save(@RequestBody HrLeave data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeave(data));
    }

    @RequestMapping("/save-config")
    public AppResponse saveConfig(@RequestBody HrLeave data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveConfig(data));
    }

    @RequestMapping("/delete-leave")
    public AppResponse delete(@RequestParam("LEAVE_NO") Long leaveNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteLeave(leaveNo));
    }

    @RequestMapping("/save-leave-adv-priroty")
    public AppResponse save(@RequestBody HrLeaveAdvPriority data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeavePirioty(data));
    }

    @RequestMapping("/delete-leave-adv-priroty")
    public AppResponse deleteleave(@RequestParam("LEAVE_ADV_NO") Long leaveAdvNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePriroty(leaveAdvNo));
    }

    @RequestMapping("/save-leave-prev-sal")
    public AppResponse save(@RequestBody List<HrLeavePrevSal> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeavePrevSal(dataList));
    }

    @RequestMapping("/save-leave-sal-element")
    public AppResponse saveElement(@RequestBody List<HrLeaveSalaryElement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeaveSalaryElement(dataList));
    }

    @RequestMapping("/save-apply-default-rule")
    public AppResponse processApply(@RequestBody List<HrLeavepol> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processApplyRule(dataList));
    }

}
