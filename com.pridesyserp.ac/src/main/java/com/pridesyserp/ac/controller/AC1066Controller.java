/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Particular;
import com.pridesyserp.ac.service.AC1066Service;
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
@RestController(value = "AC1066Controller")
@RequestMapping(value = {"/ac/ac1066"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1066Controller extends BaseController {

    @Autowired
    AC1066Service service;

    @RequestMapping("/save-particular")
    public AppResponse saveParticular(@RequestBody List<Particular> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }

}
