/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcEmpCostcenter;
import com.pridesyserp.ac.model.EmpCostcenter;
import com.pridesyserp.ac.service.AC1289Service;
import com.pridesyserp.core.model.AppResponse;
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
@RestController(value = "AC1289Controller")
@RequestMapping(value = {"/ac/ac1289"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})

public class AC1289Controller extends BaseController {

    @Autowired
    AC1289Service service;

    @RequestMapping("/save-cost-center")
    public AppResponse saveCostCenter(@RequestBody List<EmpCostcenter> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }
    
      @RequestMapping("/save-cost-center1")
    public AppResponse saveCostCenter1(@RequestBody List<AcEmpCostcenter> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCostCenter1(dataList));
    }

}
