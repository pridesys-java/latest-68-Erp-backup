/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrJobgroup;
import com.pridesyserp.hr.jpa.entity.HrJobgroupdtl;
import com.pridesyserp.hr.service.HR1115Service;
import java.util.List;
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
@RestController(value = "Hr1115Controller")
@RequestMapping(value = {"/hr/hr1115"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1115Controller extends BaseController {    
    @Autowired
    HR1115Service service;

    @RequestMapping("/save-roster-employee-group")
    public AppResponse saveJobgroup(@RequestBody HrJobgroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveJobgroup(data));
    }    
    
       
    @RequestMapping("/remove-roster-employee-group")
    public AppResponse delete(@RequestParam("JOBGROUP_NO") Long jobGroupNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(jobGroupNo));
    }
    
     @RequestMapping("/save-roster-employee-group-dtl")

    public AppResponse save(@RequestBody List<HrJobgroupdtl> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.save(dataList));
    }
  
    
}
