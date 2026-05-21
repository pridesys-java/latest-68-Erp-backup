/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvReqDocVerMem;
import com.pridesyserp.hr.service.HR1189Service;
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
 * HR_hr1189 Monitoring & Approval
 */
@RestController(value = "Hrhr1189Controller")
@RequestMapping(value = {"/hr/hr1189"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1189Controller extends BaseController {

    @Autowired
    HR1189Service service;
 
    @RequestMapping("/save-assign-member")
    public AppResponse saveApprovalPath(@RequestBody List<HrLoanAdvReqDocVerMem> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }


}
