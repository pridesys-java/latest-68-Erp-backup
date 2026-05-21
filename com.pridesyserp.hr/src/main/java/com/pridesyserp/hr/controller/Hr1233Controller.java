package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1233Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqOrder;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqOrderApproval;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1233"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1233Controller extends BaseController{

    @Autowired
    HR1233Service service;

        @RequestMapping("/hr-promtransreq-order-single")
    public AppResponse hrPromtransreqOrderSingle(@RequestBody HrPromtransreqOrder data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtransreqOrderSingle(data));
    }

        @RequestMapping("/hr-promtran-order-apprval-list")
    public AppResponse hrPromtranOrderApprvalList(@RequestBody List<HrPromtransreqOrderApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtranOrderApprvalList(data));
    }

    //#API_SECTION#


} 
