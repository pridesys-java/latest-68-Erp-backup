/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1325Dto;
import com.pridesyserp.hr.dto.Hr_1325_Dto_parent;
import com.pridesyserp.hr.jpa.entity.HrFuelBill;
import com.pridesyserp.hr.jpa.entity.HrFuelBillMst;
import com.pridesyserp.hr.service.HR1325Service;
import com.pridesyserp.hr.service.HR1326Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1326"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1326Controller extends BaseController{
    
    @Autowired
    HR1326Service service;



    @RequestMapping("/save-service-item")
    public AppResponse saveServiceItem(@RequestBody List<Map<String, Object>> request){
        return AppResponse.build(HttpStatus.OK).body(service.saveServiceItem(request));
    }
    
}
