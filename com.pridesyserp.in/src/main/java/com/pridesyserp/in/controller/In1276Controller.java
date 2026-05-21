/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InPuregp;
import com.pridesyserp.in.jpa.entity.InPuregptask;
import com.pridesyserp.in.service.IN1276Service;
import java.util.List;
import java.util.Map;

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
@RestController(value = "In1276Controller")
@RequestMapping(value = {"/in/in1276"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1276Controller extends BaseController {

    @Autowired
    IN1276Service service;

    @RequestMapping("/save-pur-egp")
    public AppResponse saveInWorkorder(@RequestBody Map<String, Object> data) {
        return service.saveInPuregp(data);
    }

    @RequestMapping("/remove-pur-egp")
    public AppResponse deleteWorkOrder(
            @RequestParam("PEGP_NO") Long perGpNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deletePreq(perGpNo));
    }

    @RequestMapping("/save-pur-eg-task")
    public AppResponse saveInWoterm(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInWoterm(dataList));
    }

    

}

