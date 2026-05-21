/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrEarlypol;
import com.pridesyserp.hr.service.HR1158Service;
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
 * @author LENOVO
 */
@RestController(value = "Hr1158Controller")
@RequestMapping(value = {"/hr/hr1158"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1158Controller extends BaseController {

    @Autowired
    HR1158Service service;

    @RequestMapping("/save-early-leave-pol")
    public AppResponse saveHrLeaveopbal(@RequestBody List<HrEarlypol> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveEarlypol(dataList));
    }

}
