/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrPension;
import com.pridesyserp.hr.service.HR1201Service;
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
 * @author Asif Ahmed on April 12, 2022
 */
@RestController(value = "hr1201Controller")
@RequestMapping(value = {"/hr/hr1201"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1201Controller extends BaseController {

    @Autowired
    HR1201Service service;

    @RequestMapping("/save-pension")
    public AppResponse save(@RequestBody HrPension data) {
        
        HrPension res = service.save(data);
        return AppResponse.build(HttpStatus.OK).body(res);
    }

    @RequestMapping("/delete-pension")
    public AppResponse deletePayrollElement(
            @RequestParam("TYPE") String TYPE, 
            @RequestParam("ID") Long ID) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePayrollElement(TYPE, ID));
    }

}
