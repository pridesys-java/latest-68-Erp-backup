/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.entity.GrBookingacc;
import com.pridesyserp.kn.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.service.KN1006Service;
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
@RequestMapping(value = {"/kn/kn1006"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1006Controller extends BaseController{
    
    @Autowired
    KN1006Service service;

    @RequestMapping("/gr-booking-single")
    public AppResponse grBookingSingle(@RequestBody KnGrBooking data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
    }

    @RequestMapping("/gr-bookingorder-list")
    public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
    }

    @RequestMapping("/gr-bookingaccdtl-list")
    public AppResponse grOrderaccdtlList(@RequestBody List<GrBookingaccdtl> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grOrderaccdtlList(data));
    }

    @RequestMapping("/gr-bookingacc-list")
    public AppResponse grBookingaccList(@RequestBody List<GrBookingacc> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBookingaccList(data));
    }
    
}
