/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrJobtitle;
import com.pridesyserp.hr.service.HR1020Service;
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
 * HR_1020 Jobtitle Setup
 */
@RestController(value = "Hr1020Controller")
@RequestMapping(value = {"/hr/hr1020"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1020Controller extends BaseController {

    @Autowired
    HR1020Service service;

    @RequestMapping("/save-jobtitle")
    public AppResponse save(@RequestBody HrJobtitle data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveJobtitle(data));
    }
    
    @RequestMapping("/remove-jobtitle")
    public AppResponse delete(@RequestBody HrJobtitle data) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    

    //#API_SECTION#

}
