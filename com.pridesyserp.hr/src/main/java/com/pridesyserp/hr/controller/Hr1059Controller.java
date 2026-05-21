/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1059Dto;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import com.pridesyserp.hr.service.HR1059Service;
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
 * Manual Attendance Register ( HR_1059)
 */
@RestController(value = "Hr1059Controller")
@RequestMapping(value = {"/hr/hr1059"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1059Controller extends BaseController {

    @Autowired
    HR1059Service service;

    @RequestMapping("/save-attendance")
    public AppResponse saveAttendence(@RequestBody List<HrAttendance> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAttendence(dataList));
    }

   

    @RequestMapping("/save-attendance-correction")
    public AppResponse save(@RequestBody HrAttendance data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAttendanceCorrection(data));
    }
    
     @RequestMapping("/remove-attendance")
    public AppResponse delete(@RequestParam("ATND_NO") Long atndNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(atndNo));
    }
    
     @RequestMapping("/save-attendance-rp")
    public AppResponse saveAttndenceRp(@RequestBody List<HR1059Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAttndenceRp(dataList));
    }
    //FG_HR1059_ATTN_REGISTER
     @RequestMapping("/get-attn-register")
    public AppResponse getOtStatus(@RequestBody HrAttendance dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.getOtStatus(dataList));
    }

}
