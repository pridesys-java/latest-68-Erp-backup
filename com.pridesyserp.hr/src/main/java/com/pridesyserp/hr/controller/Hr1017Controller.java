/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.RedisService;
import com.pridesyserp.hr.dto.HR1017Dto;
import com.pridesyserp.hr.dto.HRSalaryDto;

import com.pridesyserp.hr.service.HR1017Service;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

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
 * Salary Process
 */
@RestController(value = "Hr1017Controller")
@RequestMapping(value = {"/hr/hr1017"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1017Controller extends BaseController {

    @Autowired
    HR1017Service service;
    
    @Autowired
    RedisService redisService;

    @RequestMapping("/process-employee")
    public AppResponse saveSalary(@RequestBody List<HRSalaryDto> dataList) {
        try{
            return AppResponse.build(HttpStatus.OK).body(service.saveSalary(dataList));
        } catch(Exception ex){
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).message(ex.getMessage());
        }
    }
    
    @RequestMapping("/process-employee-sts")
    public AppResponse processSalaryStatistics(@RequestParam("COMPANY_NO") long COMPANY_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.getSalaryProcessSts(COMPANY_NO));
    }
    
    @RequestMapping("/stop-salary-process")
    public AppResponse stopSalaryProcess(@RequestParam("COMPANY_NO") long COMPANY_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.stopSalaryProcess(COMPANY_NO));
    }

    @RequestMapping("/remove-salary-process")
    public AppResponse removeSalaryProcess(@RequestBody List<HR1017Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.removeSalaryProcess(dataList));
    }

    @RequestMapping("/test")
    public AppResponse test() {
        try {
            Thread.sleep(10000000);
        } catch (InterruptedException ex) {
            Logger.getLogger(Hr1017Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        return AppResponse.build(HttpStatus.OK).body("Ok");
    }

    
}
