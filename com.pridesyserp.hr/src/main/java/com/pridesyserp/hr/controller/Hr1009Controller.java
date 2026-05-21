/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HrConfigDto;
import com.pridesyserp.hr.jpa.entity.HrConfig;
import com.pridesyserp.hr.jpa.entity.HrShift;
import com.pridesyserp.hr.service.HR1009Service;

import java.util.Map;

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
 * HR_1009 Time & Shift
 */
@RestController(value = "Hr1009Controller")
@RequestMapping(value = {"/hr/hr1009"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1009Controller extends BaseController {

    @Autowired
    HR1009Service service;

    @RequestMapping("/save-shift")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveShift(data));
    }

     @RequestMapping("/save-config")
    public AppResponse save(@RequestBody HrConfigDto data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveConfigData(data));
    }
    

        @RequestMapping("/save-config1")
    public AppResponse save(@RequestBody HrConfig data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveConfig(data));
    }
    

      
    @RequestMapping("/remove-shift")
    public AppResponse delete(@RequestParam("SHIFT_NO") Long shiftNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(shiftNo));
    }
}
