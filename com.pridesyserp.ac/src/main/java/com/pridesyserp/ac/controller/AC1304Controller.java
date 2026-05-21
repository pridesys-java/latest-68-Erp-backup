package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcLccosttemplate;
import com.pridesyserp.ac.service.AC1304Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1304Controller")
@RequestMapping(value = {"/ac/ac1304"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1304Controller extends BaseController {

//remove-chart
    
    private  AC1304Service service;
    private  AuthService authService;

    @Autowired
    public AC1304Controller(AC1304Service _service, AuthService authService) {
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping("/save-lccosttemplate")
    public AppResponse saveVoucher(@RequestBody AcLccosttemplate data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLccosttemplate(data));
    }

    @RequestMapping("/remove-lccosttemplate")
    public AppResponse removeAcLccosttemplate(@RequestParam("LCCOSTTEMPLATE_NO") Long lccosttemplateNo) {
        return AppResponse.build(HttpStatus.OK).body(service.removeLccosttemplateSingle(lccosttemplateNo));
    }
    
    @RequestMapping("/remove-dtl-single")
    public AppResponse removeVoucherDtlSingle(@RequestParam("LCCOSTTEMPLATEDTL_NO") Long lccosttemplatedtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.removeLccosttemplatedtlSingle(lccosttemplatedtlNo));
    }

}
