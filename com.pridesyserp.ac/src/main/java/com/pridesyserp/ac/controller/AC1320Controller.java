/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcBusinessArea;
import com.pridesyserp.ac.service.AC1320Service;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Ac1320Controller")
@RequestMapping(value = {"/ac/ac1320"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1320Controller extends BaseController{
    
    @Autowired
    AC1320Service service;

    @RequestMapping("/save-acbusinessarea")
    public AppResponse save(@RequestBody AcBusinessArea data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAcBusinessArea(data));
    }
    @RequestMapping("/remove-acbusinessarea")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
}
