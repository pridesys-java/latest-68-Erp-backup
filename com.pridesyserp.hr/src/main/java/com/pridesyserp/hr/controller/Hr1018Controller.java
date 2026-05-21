/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1018Dto;
import com.pridesyserp.hr.service.HR1018Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1018_PAY_SALARY
 */
@RestController(value = "Hr1018Controller")
@RequestMapping(value = {"/hr/hr1018"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1018Controller extends BaseController {

    @Autowired
    HR1018Service service;

    @RequestMapping("/save-salary")
    public AppResponse updateSalary(@RequestBody List<HR1018Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSalary(dataList));
    }

//    @RequestMapping("/remove-salary")
//    public AppResponse removeSalary(@RequestBody List<HR1018Dto> dataList) {
//        return AppResponse.build(HttpStatus.OK).body(service.deleteSalary(dataList));
//    }

}
