/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrRepSortField;
import com.pridesyserp.hr.service.HR2050Service;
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
@RestController(value = "Hr2050Controller")
@RequestMapping(value = {"/hr/hr2050"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr2050Controller extends BaseController {

    @Autowired
    HR2050Service service;

    @RequestMapping("/save-report-field")

    public AppResponse save(@RequestBody List<HrRepSortField> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

}
