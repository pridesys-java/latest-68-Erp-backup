/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockDtl;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockMst;
import com.pridesyserp.hr.service.HR1166Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1166"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1166Controller extends BaseController{
    
        
    @Autowired
    HR1166Service service;



    @RequestMapping("/save-hrattendancelockmst")
    public AppResponse HrAttendanceLockMst(@RequestBody HrAttendanceLockMst data){
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    @RequestMapping("/remove-hrattendancelockmst")
    public AppResponse delete(@RequestBody HrAttendanceLockMst data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    @RequestMapping("/remove-HrAttendanceLockDtl")
    public AppResponse delete(@RequestBody List<HrAttendanceLockDtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    
    
    
    
}
