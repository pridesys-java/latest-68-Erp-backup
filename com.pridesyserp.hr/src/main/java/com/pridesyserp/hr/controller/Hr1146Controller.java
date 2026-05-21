/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrServicesMst;
import com.pridesyserp.hr.jpa.entity.HrServiceItem;
import com.pridesyserp.hr.service.HR1146Service;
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
 * HR_1146 Different Services of HR
 */
@RestController(value = "Hr1146Controller")
@RequestMapping(value = {"/hr/hr1146"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1146Controller extends BaseController {
    
      @Autowired
    HR1146Service service;

    @RequestMapping("/save-service")
    public AppResponse save(@RequestBody HrServicesMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveService(data));
    }
    
     @RequestMapping("/save-items")
      public AppResponse saveHealth(@RequestBody List<HrServiceItem> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveItems(dataList));
    }
      
       
    @RequestMapping("/remove-service")
    public AppResponse delete(@RequestParam("SERVICES_NO") Long serviceNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(serviceNo));
    }
  
    
}
