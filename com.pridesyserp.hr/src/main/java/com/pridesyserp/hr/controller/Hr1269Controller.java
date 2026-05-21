package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1269Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrDiscipClaimApproval;
import com.pridesyserp.hr.jpa.entity.HrDiscipClaim;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1269"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1269Controller extends BaseController{

    @Autowired
    HR1269Service service;

    @RequestMapping("/hr-discip-claim-approval")
    public AppResponse hrDiscipClaimApproval(@RequestBody List<HrDiscipClaimApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrDiscipClaimApproval(data));
    }
    @RequestMapping("/hr-discip-claim")
    public AppResponse hrDiscipClaim(@RequestBody HrDiscipClaim data){
        return AppResponse.build(HttpStatus.OK).body(service.hrDiscipClaim(data));
    }
    //#API_SECTION#


} 
