/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Moneyadjust;
import com.pridesyserp.ac.service.AC1288Service;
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
@RestController(value = "AC1288Controller")
@RequestMapping(value = {"/ac/ac1288"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1288Controller{

    @Autowired
    AC1288Service service;

    @RequestMapping("/save-money-adjust")
    public AppResponse saveMoneyadjust(@RequestBody List<Moneyadjust> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.Moneyadjust(dataList));
    }

}
