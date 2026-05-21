
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.dto.SaCompanyDto;
import com.pridesyserp.sa.service.SA1001Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController(value = "Sa1001Controller")
@RequestMapping(value = {"/sa/sa1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1001Controller extends BaseController{
    
    @Autowired
    SA1001Service service;

    @RequestMapping("/save-saorganization")
    public AppResponse save(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaOrganization(data));
    }
    @RequestMapping("/remove-saorganization")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
    @RequestMapping("/save-sacompany")
    public AppResponse save(@RequestBody SaCompanyDto data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaCompany(data));
    }
    
}
