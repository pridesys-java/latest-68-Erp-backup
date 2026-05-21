/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.service.HR1138Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1138 Attendance Data Process
 */
@RestController(value = "Hr1138Controller")
@RequestMapping(value = {"/hr/hr1138"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1138Controller extends BaseController {

    @Autowired
    HR1138Service service;

//    @RequestMapping("/process-attn")
//    public AppResponse processReload(
//            @RequestParam("START_DATE") Date stDate,
//            @RequestParam("END_DATE") Date endDate,
//            @RequestParam(required = false, name = "BU_NO") Long buNo,
//            @RequestParam(required = false, name = "JOBTITLE_NO") Long jobTitleNo,
//            @RequestParam(required = false, name = "LINE_NO") Long lineNo,
//            @RequestParam(required = false, name = "EMP_NO") Long empNo,
//            @RequestParam(required = false, name ="HR_TYPE") Long hrType
//    ) {
//        return AppResponse.build(HttpStatus.OK).body(service.processAttn(stDate, endDate, buNo, jobTitleNo, lineNo, empNo, hrType));
//    }
    @RequestMapping("/process-attn")
    public AppResponse processAttn(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.processAttn(data));
    }
    
      @RequestMapping("/proc-gen-out-time")
    public AppResponse processGenOutTime(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.processGenOutTime(data));
    }
}
