/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaBu;
import com.pridesyserp.sa.service.SA1059Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1059Controller")
@RequestMapping(value = {"/sa/sa1059"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1059Controller extends BaseController{
    
    @Autowired
    SA1059Service service;

    @RequestMapping("/save-sabu")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaBu(data));
    }
    @RequestMapping("/remove-sabu")
    public AppResponse delete(@RequestParam("BU_NO") Long buNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(buNo));
    }
    
}
