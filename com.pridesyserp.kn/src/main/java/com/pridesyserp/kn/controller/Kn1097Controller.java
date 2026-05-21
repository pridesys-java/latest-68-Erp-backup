package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.service.KN1097Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.GrBookingacc;
import com.pridesyserp.kn.jpa.entity.GrBookingaccdtl;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;



@RestController
@RequestMapping(value = {"/kn/kn1097"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1097Controller extends BaseController{

    @Autowired
    KN1097Service service;

        @RequestMapping("/gr-bookingacc-list")
    public AppResponse grBookingaccList(@RequestBody List<GrBookingacc> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingaccList(data));
    }

        @RequestMapping("/gr-booking-single")
    public AppResponse grBookingSingle(@RequestBody KnGrBooking data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
    }

        @RequestMapping("/gr-bookingaccdtl-list")
    public AppResponse grBookingaccdtlList(@RequestBody List<GrBookingaccdtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingaccdtlList(data));
    }

        @RequestMapping("/gr-bookingorder-list")
    public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
    }

    //#API_SECTION#




} 
