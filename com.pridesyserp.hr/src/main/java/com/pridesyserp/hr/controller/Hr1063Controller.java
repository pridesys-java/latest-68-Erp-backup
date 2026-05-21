/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLeavetran;
import com.pridesyserp.hr.service.HR1063Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Hr1063Controller")
@RequestMapping(value = {"/hr/hr1063"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1063Controller extends BaseController {

    @Autowired
    HR1063Service service;

    @RequestMapping("/save-manual-leave")
    public AppResponse saveManualLeave(@RequestBody HrLeavetran data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveManualLeave(data));
    }

   
   
}
