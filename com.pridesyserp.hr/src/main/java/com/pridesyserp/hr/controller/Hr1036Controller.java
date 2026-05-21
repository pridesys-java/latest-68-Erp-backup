/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.BmLetter;
import com.pridesyserp.hr.jpa.entity.HrTransfer;
import com.pridesyserp.hr.service.HR1036Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * HR_1036 Transfer/Promotion
 */
@RestController(value = "Hr1036Controller")
@RequestMapping(value = {"/hr/hr1036"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1036Controller extends BaseController {

    @Autowired
    HR1036Service service;

//    @RequestMapping("/save-transfer")
//    public AppResponse saveTranser(@RequestBody List<HrTransfer> data) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveTransfer(data));
//    }
    @RequestMapping("/save-transfer")
    public AppResponse saveTranser(@RequestBody HrTransfer data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveProcessTransfer(data));
    }

    @RequestMapping("/save-letter")
    public AppResponse saveLetter(@RequestBody List<BmLetter> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItems(dataList));
    }

    @RequestMapping("/process-mass-entry")
    public AppResponse processMassEntry(@RequestBody List<HrTransfer> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processMassEntry(dataList));
    }

    @RequestMapping("/process-remove")
    public AppResponse processDelete(@RequestBody HrTransfer data) {
        return AppResponse.build(HttpStatus.OK).body(service.processDelete(data));

    }

    @RequestMapping("/get-emp-gross-basic")
    public AppResponse getEmpGrossBasic(@RequestBody HrTransfer data) {
        return AppResponse.build(HttpStatus.OK).body(service.getEmpGrossBasic(data));

    }

}
