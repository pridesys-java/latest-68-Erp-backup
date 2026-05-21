/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.service.IN1153Service;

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
 * IN_1153 Transaction Update
 */
@RestController(value = "In1153Controller")
@RequestMapping(value = {"/in/in1153"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1153Controller extends BaseController {

    @Autowired
    IN1153Service service;

    @RequestMapping("/save-trn")
    public AppResponse saveTransaction(@RequestBody Map<String, Object> data) {
        return service.saveTransaction(data);
    }

}
