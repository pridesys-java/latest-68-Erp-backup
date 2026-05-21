/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrOrderacc;
import com.pridesyserp.kn.jpa.entity.GrOrderaccsizedtl;
import com.pridesyserp.kn.jpa.entity.KnGrBooking;
import com.pridesyserp.kn.service.KN1003Service;
import com.pridesyserp.kn.service.KN1093Service;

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
 * @author Md. Meher Dewan
 */
@RestController
@RequestMapping(value = {"/kn/kn1093"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1093Controller extends BaseController{
    
    @Autowired
    KN1093Service service;

    @RequestMapping("/save-gr-booking")
    public AppResponse grOrderaccList(@RequestBody KnGrBooking data) {
    	KnGrBooking returnData = service.saveGrBooking(data);
    	
    	if (returnData.BOOKING_ID.equals("KN1093NotDelete")) {
    		return AppResponse.build(HttpStatus.CONFLICT).body("Can not delete for child found of "+returnData.BOOKING_NO);
		}else {
			return AppResponse.build(HttpStatus.OK).body(returnData);
		}
    }

 

    
}
