package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.kn.service.KN1004Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.jpa.entity.GrBookingorder;
import com.pridesyserp.kn.jpa.entity.GrBookingfabyarn;





@RestController
@RequestMapping(value = {"/kn/kn1004"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1004Controller extends BaseController{

    @Autowired
    KN1004Service service;

    @RequestMapping("/gr-booking-single")
    public AppResponse grBookingSingle(@RequestBody KnGrBooking data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingSingle(data));
    }

    @RequestMapping("/gr-bookingorder-list")
    public AppResponse grBookingorderList(@RequestBody List<GrBookingorder> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingorderList(data));
    }

    @RequestMapping("/gr-bookingfabyarn-list")
    public AppResponse grBookingfabyarnList(@RequestBody List<GrBookingfabyarn> data){
        return AppResponse.build(HttpStatus.OK).body(service.grBookingfabyarnList(data));
    }

    //#API_SECTION#





} 
