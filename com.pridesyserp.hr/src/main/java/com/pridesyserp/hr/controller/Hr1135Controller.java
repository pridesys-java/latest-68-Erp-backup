/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSaLookupdtl;
import com.pridesyserp.hr.service.HR1135Service;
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
 * HR_1135 Demographic Information
 */
@RestController(value = "Hr1135Controller")
@RequestMapping(value = {"/hr/hr1135"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1135Controller extends BaseController {

    @Autowired
    HR1135Service service;


    @RequestMapping("/save-demographic-info")
    public AppResponse saveHealth(@RequestBody List<HrSaLookupdtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

    @RequestMapping("/remove-thana")
    public AppResponse deleteThana(@RequestParam("THANA_NO") Long thanaNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteThana(thanaNo));
    }
    
    @RequestMapping("/remove-union")
    public AppResponse deleteUnion(@RequestParam("UNION_NO") Long unionNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteUnion(unionNo));
    }
    
    @RequestMapping("/remove-district")
    public AppResponse deleteDistric(@RequestParam("DISTRICT_NO") Long unionNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteDistric(unionNo));
    }
}
