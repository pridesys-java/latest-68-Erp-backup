/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1217Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionSalary;
import com.pridesyserp.hr.service.HR1217Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1217"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1217Controller extends BaseController {
    
    @Autowired
    HR1217Service service;

    @RequestMapping("/save-hrpensionsalary")
    public AppResponse save(@RequestBody List<HrPensionSalary> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    @RequestMapping("/remove-hrpensionsalary")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
    @RequestMapping("/create-pensionsalary")
    public AppResponse pensionSalary(@RequestBody List<HR1217Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.pensionSalary(data));
    }
}
