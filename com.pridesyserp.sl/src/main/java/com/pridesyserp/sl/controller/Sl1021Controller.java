/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.service.SL1021Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Sl1021Controller")
@RequestMapping(value = {"/sl/sl1021"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1021Controller extends BaseController {

    @Autowired
    SL1021Service service;

    @RequestMapping("/save-sales-contract")
    public AppResponse delete(@RequestParam("UD_RCV") Long udRcv,
            @RequestParam("CONTRACT_AM_NO") Long contractAmNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(udRcv, contractAmNo));
    }

}
