/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrOtemp;
import com.pridesyserp.hr.jpa.entity.HrOtreq;
import com.pridesyserp.hr.jpa.entity.HrZone;
import com.pridesyserp.hr.service.HR1100Service;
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
 * HR_1100 Over Time requisition
 */
@RestController(value = "Hr1100Controller")
@RequestMapping(value = {"/hr/hr1100"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1100Controller extends BaseController {

    @Autowired
    HR1100Service service;
//4
    @RequestMapping("/save-ot-req")
    public AppResponse save(@RequestBody HrOtreq data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveOtReq(data));
    }
    //3
    @RequestMapping("/save-zone")

    public AppResponse save(@RequestBody List<HrZone> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveZone(dataList));
    }

        @RequestMapping("/remove-ot-req")
    public AppResponse deleteOtReq(
            @RequestParam("REQ_NO") Long reqNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteOtReq(reqNo));
    }

    @RequestMapping("/remove-ot-req-dtl")
    public AppResponse deleteOtReqDtl(
            @RequestParam("REQDTL_NO") Long reqDtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteOtReqDtl(reqDtlNo));
    }
    
    @RequestMapping("/process-ot-emp")
    public AppResponse process(@RequestBody List<HrOtreq> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processOtEmp(dataList));
    }
    //ok
     @RequestMapping("/save-ot-emp")

    public AppResponse saveOtEmp(@RequestBody List<HrOtemp> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveOtEmp(dataList));
    }
    
     @RequestMapping("/save-add-all-emp")

    public AppResponse saveAddAllEmployee(@RequestBody List<HrOtemp> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAddAllEmployee(dataList));
    }
    //2
    @RequestMapping("/save-add-all-emp-list")

    public AppResponse saveAddAllEmp(@RequestBody List<HrOtemp> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAddAllEmp(dataList));
    }
}
