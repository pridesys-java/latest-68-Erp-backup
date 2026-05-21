/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1289Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.entity.HrPensionSalary;
import com.pridesyserp.hr.service.HR1289Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1289"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1289Controller extends BaseController {
    
    @Autowired
    HR1289Service service;

    @RequestMapping("/save-hrincrement")
    public AppResponse HrIncrement(@RequestBody List<HrIncrement> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    @RequestMapping("/remove-hrincrement")
    public AppResponse delete(@RequestBody List<HrIncrement> data) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
    @RequestMapping("/create-increment")
    public AppResponse createPensionPayroll(@RequestBody List<HR1289Dto> data) throws Exception{
        return AppResponse.build(HttpStatus.OK).body(service.createIncrementProcess(data));
    }
    
    @RequestMapping("/delete-multiincrement")
    public AppResponse multiDeleteincrement(@RequestBody List<HR1289Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.multiDeleteincrement(data));
    }
    
    @RequestMapping("/delete-increment")
    public AppResponse Deleteincrement(@RequestBody List<HR1289Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.Deleteincrement(data));
    }
    
}
