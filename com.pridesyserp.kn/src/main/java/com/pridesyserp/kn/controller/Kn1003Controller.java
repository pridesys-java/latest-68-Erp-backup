/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrOrderacc;
import com.pridesyserp.kn.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.kn.service.KN1003Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@RestController
@RequestMapping(value = {"/kn/kn1003"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1003Controller extends BaseController{
    
    @Autowired
    KN1003Service service;

    @RequestMapping("/gr-orderacc-list")
    public AppResponse grOrderaccList(@RequestBody List<GrOrderacc> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccList(data));
    }

    @RequestMapping("/gr-orderacc-sizedtl-list")
    public AppResponse grOrderaccSizedtlList(@RequestBody List<GrOrderaccsizedtl> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccSizedtlList(data));
    }

    
}
