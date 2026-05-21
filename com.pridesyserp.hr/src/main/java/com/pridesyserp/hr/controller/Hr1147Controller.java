package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrServiceUser;
import com.pridesyserp.hr.jpa.entity.HrServiceaprvMst;
import com.pridesyserp.hr.service.HR1147Service;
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
 * //HR_1147 Services Item Req Approval Set-Up
 */
@RestController(value = "Hr1147Controller")
@RequestMapping(value = {"/hr/hr1147"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1147Controller extends BaseController {

    @Autowired
    HR1147Service service;

    @RequestMapping("/save-service-aprv")
    public AppResponse save(@RequestBody HrServiceaprvMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItems(data));
    }

//    @RequestMapping("/remove-service-aprv")
//    public AppResponse delete(@RequestBody List<HrServiceaprvMst> data) {
//        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
//    }

    @RequestMapping("/remove-service-aprv")
    public AppResponse delete(@RequestParam("SERVICEAPRV_NO") Long serviceAprvNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(serviceAprvNo));
    }
    @RequestMapping("/remove-service-aprv-dtl")
    public AppResponse deleteServiceApprove(@RequestParam("SERVICEAPRVDTL_NO") Long serviceAprvDtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteServiceApprove(serviceAprvDtlNo));
    }
    
    @RequestMapping("/create-bu-name")
    public AppResponse create(@RequestBody HrServiceaprvMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
}
