/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrShiftHourlyPol;
import com.pridesyserp.hr.service.HR1145Service;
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
 * HR_1145 Shift Allowance (Hourly)
 */
@RestController(value = "Hr1145Controller")
@RequestMapping(value = {"/hr/hr1145"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1145Controller extends BaseController {

    @Autowired
    HR1145Service service;

    @RequestMapping("/save-shift-hourly-pool")
    public AppResponse saveHourlyPool(@RequestBody List<HrShiftHourlyPol> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveShiftHourlyPool(dataList));
    }
    
    @RequestMapping("/save-shift-element-pool")
    public AppResponse saveShiftElementPool(@RequestBody HrElementPolMst dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveShiftElementPool(dataList));
    }
    
    @RequestMapping("/delete-shift-element-pool")
    public AppResponse deleteShiftElementPool(@RequestParam("ELEMENT_POL_MST_NO") Long ELEMENT_POL_MST_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteShiftElementPool(ELEMENT_POL_MST_NO));
    }

}
