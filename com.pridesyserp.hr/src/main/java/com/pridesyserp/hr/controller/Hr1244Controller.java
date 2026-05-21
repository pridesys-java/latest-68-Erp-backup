/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrPrlApp;
import com.pridesyserp.hr.service.HR1244Service;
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
 * @author Asif Ahmed on August 30, 2022
 */
@RestController(value = "Hr1244Controller")
@RequestMapping(value = {"/hr/hr1244"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1244Controller extends BaseController {

    @Autowired
    HR1244Service service;

    @RequestMapping("/save-prl")
    public AppResponse savePrl(@RequestBody HrPrlApp dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.savePrlApp(dataList));
    }

    @RequestMapping("/delete-prl")
    public AppResponse delete(
            @RequestParam("PRL_APP_NO") Long PRL_APP_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePrl(PRL_APP_NO));
    }

    @RequestMapping("/hr-prl-app")
    public AppResponse hrPrlApp(@RequestBody HrPrlApp data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPrlApp(data));
    }

    //#API_SECTION#

}
