/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitMst;
import com.pridesyserp.hr.service.HR1177Service;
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
@RestController(value = "hr1177Controller")
@RequestMapping(value = {"/hr/hr1177"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1177Controller extends BaseController {

    @Autowired
    HR1177Service service;

    @RequestMapping("/save-payroll-element-policy")
    public AppResponse save(@RequestBody HrElementPolMst data) {
        
        HrElementPolMst res = service.save(data);
        return AppResponse.build(HttpStatus.OK).body(res);
    }

//    @RequestMapping("/remove-payroll-element-policy")
//    public AppResponse deletePayrollElement(
//            @RequestParam("TYPE") Long TYPE),
//            @RequestParam("ID") Long ID), {
//        return AppResponse.build(HttpStatus.OK).body(service.deletePayrollElement(TYPE, ID));
//    }

    @RequestMapping("/remove-payroll-element-policy")
    public AppResponse deletePayrollElement(
            @RequestParam("TYPE") String TYPE, 
            @RequestParam("ID") Long ID) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePayrollElement(TYPE, ID));
    }

}
