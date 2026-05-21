/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaIdGeneration;
import com.pridesyserp.sa.service.SA1017Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1017Controller")
@RequestMapping(value = {"/sa/sa1017"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1017Controller extends BaseController{
    
    @Autowired
    SA1017Service service;

    @RequestMapping("/save-saidgeneration")
    public AppResponse save(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaIdGeneration(data));
    }
    @RequestMapping("/remove-saidgeneration")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
}
