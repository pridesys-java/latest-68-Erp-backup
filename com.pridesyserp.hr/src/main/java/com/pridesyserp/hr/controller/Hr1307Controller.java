package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1307Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPromtransFile;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1307"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1307Controller extends BaseController{

    @Autowired
    HR1307Service service;

        @RequestMapping("/hr-promtrans-file-single")
    public AppResponse hrPromtransFileSingle(@RequestBody HrPromtransFile data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtransFileSingle(data));
    }

        @RequestMapping("/hr-promtrans-approval-list")
    public AppResponse hrPromtransApprovalList(@RequestBody List<HrPromtransreqApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtransApprovalList(data));
    }

    //#API_SECTION#


} 
