/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrElementException;
import com.pridesyserp.hr.service.HR1179Service;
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
 * @author Asif Ahmed on April 07, 2022
 */
@RestController(value = "Hr1179Controller")
@RequestMapping(value = {"/hr/hr1179"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1179Controller extends BaseController {

    @Autowired
    HR1179Service service;

    @RequestMapping("/save-element-exception")
    public AppResponse saveElementException(@RequestBody List<HrElementException> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveElementException(dataList));
    }

    @RequestMapping("/delete-element-exception")
    public AppResponse delete(
            @RequestParam("ELEMENT_EXCEPTION_NO") Long ELEMENT_EXCEPTION_NO) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePrl(ELEMENT_EXCEPTION_NO));
    }

}
