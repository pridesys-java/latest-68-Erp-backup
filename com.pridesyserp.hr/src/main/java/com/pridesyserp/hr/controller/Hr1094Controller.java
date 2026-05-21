/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLine;
import com.pridesyserp.hr.service.HR1094Service;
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
 * HR_1094 Line Setup
 */
@RestController(value = "Hr1094Controller")
@RequestMapping(value = {"/hr/hr1094"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1094Controller extends BaseController {

    @Autowired
    HR1094Service service;

    @RequestMapping("/save-line")
    public AppResponse saveLine(@RequestBody List<HrLine> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLine(dataList));
    }
//    @RequestMapping("/save-line")
//    public AppResponse saveLine(@RequestBody List<HRlineDto> data) {
//        return AppResponse.build(HttpStatus.OK).body(service.save(data));
//    }

}
