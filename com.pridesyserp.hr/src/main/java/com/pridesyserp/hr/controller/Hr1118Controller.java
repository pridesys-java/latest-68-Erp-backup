/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrManpowerAllocationMst;
import com.pridesyserp.hr.service.HR1118Service;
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
 * HR_1118 Opening Manpower Strength
 */
@RestController(value = "Hr1118Controller")
@RequestMapping(value = {"/hr/hr1118"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1118Controller extends BaseController {

    @Autowired
    HR1118Service service;

    @RequestMapping("/save-manpower-allocation")
    public AppResponse save(@RequestBody HrManpowerAllocationMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItems(data));
    }

    @RequestMapping("/remove-manpower-allocation")
    public AppResponse delete(@RequestParam("ALLOCATION_MST_NO") Long allocationMstNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(allocationMstNo));
    }
}
