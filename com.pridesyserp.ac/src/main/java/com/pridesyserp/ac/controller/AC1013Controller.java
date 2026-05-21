/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.CostCenter;
import com.pridesyserp.ac.service.AC1013Service;
import com.pridesyserp.core.model.AppResponse;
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
 * @author LENOVO
 */
@RestController(value = "AC1013Controller")
@RequestMapping(value = {"/ac/ac1013"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1013Controller {

    @Autowired
    AC1013Service service;

    @RequestMapping("/save-cost-center")
    public AppResponse saveCostCenter(@RequestBody CostCenter data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCostCenter(data));
    }

    @RequestMapping("/remove-cost-center")
    public AppResponse delete(@RequestParam("COST_NO") String costNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteCostCenter(costNo));
    }
    
     @RequestMapping("/get-cost-center")
    public AppResponse getCostCenter(@RequestBody CostCenter data) {
        return AppResponse.build(HttpStatus.OK).body(service.getCostCenter(data));
    }

}
