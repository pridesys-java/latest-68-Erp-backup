/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrFuelLubricantBillPolicy;
import com.pridesyserp.hr.service.HR1324Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1324"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1324Controller extends BaseController{
    @Autowired
    HR1324Service service;

    @RequestMapping("/save-hrfuellubricantbillpolicy")
    public AppResponse HrFuelLubricantBillPolicy(@RequestBody List<HrFuelLubricantBillPolicy> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
}
