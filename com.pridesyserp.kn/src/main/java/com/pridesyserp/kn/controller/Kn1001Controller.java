/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrOrdercolor;
import com.pridesyserp.kn.jpa.entity.GrOrderprocesstemplate;
import com.pridesyserp.kn.jpa.entity.GrOrdersize;
import com.pridesyserp.kn.service.KN1001Service;
import java.util.List;
import java.util.Map;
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
@RequestMapping(value = {"/kn/kn1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1001Controller extends BaseController {
    
    @Autowired
    KN1001Service service;

    @RequestMapping("/gr-order-single")
    public AppResponse grOrderSingle(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.update(params));
    }

    @RequestMapping("/gr-ordersize-list")
    public AppResponse grOrdersizeList(@RequestBody List<GrOrdersize> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grOrdersizeList(data));
    }

    @RequestMapping("/order-color-single")
    public AppResponse orderColorSingle(@RequestBody GrOrdercolor data) {
        return AppResponse.build(HttpStatus.OK).body(service.orderColorSingle(data));
    }
    
    @RequestMapping("/gr-orderprocesstemplate-single")
    public AppResponse grOrderprocesstemplateSingle(@RequestBody GrOrderprocesstemplate data) {
        return AppResponse.build(HttpStatus.OK).body(service.grOrderprocesstemplateSingle(data));
    }
}
