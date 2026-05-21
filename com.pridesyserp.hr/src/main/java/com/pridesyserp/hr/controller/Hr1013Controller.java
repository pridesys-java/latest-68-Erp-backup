/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1013Dto;

import com.pridesyserp.hr.jpa.entity.HrLeaveattach;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;

import com.pridesyserp.hr.service.HR1013Service;
import java.sql.Date;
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
 * HR_1013 Leave Application
 */
@RestController(value = "Hr1013Controller")
@RequestMapping(value = {"/hr/hr1013"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1013Controller extends BaseController {

    @Autowired
    HR1013Service service;

    @RequestMapping("/save-leave-trn")
    public AppResponse save(@RequestBody HrLeavetran data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeaveTran(data));
    }

    @RequestMapping("/remove-leave-trn")
    public AppResponse delete(@RequestParam("LEAVETRAN_NO") Long leaveTran) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(leaveTran));
    }

    @RequestMapping("/remove-leave-trn-approval")
    public AppResponse deleteApproval(@RequestParam("LEAVETRAN_NO") Long leaveTran) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteApproval(leaveTran));
    }
    @RequestMapping("/save-leave-attach")
    public AppResponse saveLeaveAttach(@RequestBody HrLeaveattach data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeaveAttach(data));
    }
    
    @RequestMapping("/period-balance")
    public AppResponse createPensionPayroll(@RequestBody HR1013Dto data){
        return AppResponse.build(HttpStatus.OK).body(service.periodBalance(data));
    }

//    @RequestMapping("/period-balance")
//    public AppResponse periodBalance(@RequestParam("LEAVE_NO") Long leaveNo,
//            @RequestParam("EMP_NO") Long empNo,
//            @RequestParam("START_PERIOD_DATE") Date stPeriodDate,
//            @RequestParam("END_PERIOD_DATE") Date endPeriodDate
//    ) {
//        return AppResponse.build(HttpStatus.OK).body(service.periodBalance(leaveNo, empNo, stPeriodDate,
//                endPeriodDate));
//    }
}
