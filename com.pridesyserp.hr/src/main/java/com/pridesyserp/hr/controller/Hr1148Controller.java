/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrServiceItem;
import com.pridesyserp.hr.service.HR1148Service;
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
 * HR_1148 Service Item Requisition Approval
 */
@RestController(value = "Hr1148Controller")
@RequestMapping(value = {"/hr/hr1148"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1148Controller extends BaseController {

    @Autowired
    HR1148Service service;

//    @RequestMapping("/save-service-item")
//    public AppResponse processAttnBonus(
//            @RequestBody Map<String, Object> data
//    ) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveServiceItem(data));
//    }

     @RequestMapping("/save-service-item")
    public AppResponse save(@RequestBody HrServiceItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveServiceItem(data));
    }
}
