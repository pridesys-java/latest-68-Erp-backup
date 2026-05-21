/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1122Dto;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.service.HR1122Service;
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
 * @author LENOVO
 */
@RestController(value = "Hr1122Controller")
@RequestMapping(value = {"/hr/hr1122"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1122Controller extends BaseController  {

    @Autowired
    HR1122Service service;

    @RequestMapping("/save-leave-tran")
    public AppResponse save(@RequestBody HrLeavetran data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/period-balance")
    public AppResponse save(@RequestBody HR1122Dto data) {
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

    
    @RequestMapping("/process-manual")
    public AppResponse processManual(@RequestBody List<HrLeavetran> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processManual(dataList));
    }
    
      @RequestMapping("/process-mass-entry")
    public AppResponse processMassEntry(@RequestBody List<HrLeavetran> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processMassEntry(dataList));
    }

}
