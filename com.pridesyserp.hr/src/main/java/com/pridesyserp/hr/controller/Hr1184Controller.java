/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitMst;
import com.pridesyserp.hr.service.HR1184Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Asif Ahmed
 */
@RestController(value = "hr1184Controller")
@RequestMapping(value = {"/hr/hr1184"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1184Controller extends BaseController {

    @Autowired
    HR1184Service service;

    @RequestMapping("/save-salary-benefit")
    public AppResponse save(@RequestBody HrSalBenefitMst data) {
        
        Long sqlState = data.SQL_STATE;
        
        HrSalBenefitMst res = service.save(data);

//        if (sqlState == Model.SQL_STATE_INSERT) { // insert
//
//            service.procPostInsert(res.WO_NO, res.BU_NO);
//        }

        return AppResponse.build(HttpStatus.OK).body(res);
    }

    @RequestMapping("/remove-salary-benefit")
    public AppResponse deleteSalBenefit(
            @RequestParam("SAL_BENEFIT_MST_NO") Long SAL_BENEFIT_MST_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteSalBenefit(SAL_BENEFIT_MST_NO));
    }

}

