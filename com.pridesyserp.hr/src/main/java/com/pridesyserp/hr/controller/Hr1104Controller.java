/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrProcessHead;
import com.pridesyserp.hr.service.HR1104Service;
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
 * Salary Provision & Payment(HR_1104)
 */
@RestController(value = "Hr1104Controller")
@RequestMapping(value = {"/hr/hr1104"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1104Controller extends BaseController {

    @Autowired
    HR1104Service service;

    @RequestMapping("/save-salary")
    public AppResponse save(@RequestBody HrProcessHead data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/remove-salary")
    public AppResponse delete(@RequestParam("PROCESS_NO") Long processNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(processNo));
    }


    @RequestMapping("/process-effect-emp")
    public AppResponse processeffectedEmp(@RequestBody HrProcessHead data) {
        return AppResponse.build(HttpStatus.OK).body(service.processeffectedEmp(data));
    }
    
     @RequestMapping("/save-prov-post-voucher")
    public AppResponse saveProvPostVoucher(@RequestBody HrProcessHead data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveProvPostVoucher(data));
    }
    
     
     @RequestMapping("/save-pay-post-voucher")
    public AppResponse savePayPostVoucher(@RequestBody HrProcessHead data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePayPostVoucher(data));
    }
}
