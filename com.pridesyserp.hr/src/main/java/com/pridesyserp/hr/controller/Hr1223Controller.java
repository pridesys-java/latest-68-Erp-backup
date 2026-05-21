package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1223Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqComMember;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1223"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1223Controller extends BaseController{

    @Autowired
    HR1223Service service;

        @RequestMapping("/hr-promtranseq-approval")
    public AppResponse hrPromtranseqApproval(@RequestBody List<HrPromtransreqApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtranseqApproval(data));
    }

        @RequestMapping("/hr-promtransreq-com-member-list")
    public AppResponse hrPromtransreqComMemberList(@RequestBody List<HrPromtransreqComMember> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPromtransreqComMemberList(data));
    }

    //#API_SECTION#


} 
