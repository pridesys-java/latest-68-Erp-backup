/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.Hr1143Dto;
import com.pridesyserp.hr.service.HR1143Service;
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
 * HR_1143 Attendance synchronization
 */
@RestController(value = "Hr1143Controller")
@RequestMapping(value = {"/hr/hr1143"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1143Controller extends BaseController {

    @Autowired
    HR1143Service service;

//    @RequestMapping("/process-reload")
//    public AppResponse processReload(
//            @RequestBody Map<String, Object> data
//    ) {
//        return AppResponse.build(HttpStatus.OK).body(service.processReload(data));
//    }
    
    @RequestMapping("/process-reload")
    public AppResponse saveHealth(@RequestBody List<Hr1143Dto> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processReload(dataList));
    }

}
