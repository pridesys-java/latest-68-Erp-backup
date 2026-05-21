/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.Hr1040Dto;
import com.pridesyserp.hr.jpa.entity.HrFaultletterType;
import com.pridesyserp.hr.jpa.entity.HrFaultmanagement;
import com.pridesyserp.hr.service.HR1040Service;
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
 * HR_1040 Warning
 */
@RestController(value = "Hr1040Controller")
@RequestMapping(value = {"/hr/hr1040"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1040Controller extends BaseController {

    @Autowired
    HR1040Service service;

    
    @RequestMapping("/save-fault-management-list")
    public AppResponse save(@RequestBody List<HrFaultmanagement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

    @RequestMapping("/remove-fault-management")
    public AppResponse delete(@RequestParam("FAULTMANAGEMENT_NO") Long faultManagementNo, @RequestParam("LETTER_NO") Long letterNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(faultManagementNo, letterNo));
    }

    @RequestMapping("/save-letter-type")
    public AppResponse saveLetterType(@RequestBody List<HrFaultletterType> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLetterType(dataList));
    }
}
