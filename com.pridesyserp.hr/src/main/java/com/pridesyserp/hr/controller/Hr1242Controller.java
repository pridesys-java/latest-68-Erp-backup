package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.service.HR1242Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.jpa.entity.HrOfficeOrderText;
import com.pridesyserp.hr.jpa.entity.HrOfficeorderReceiverTemp;
//#IMPORT_SECTION#




@RestController
@RequestMapping(value = {"/hr/hr1242"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1242Controller extends BaseController{

    @Autowired
    HR1242Service service;

        @RequestMapping("/hr-prl-approve-list")
    public AppResponse hrPrlApproveList(@RequestBody List<HrPrlApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPrlApproveList(data));
    }

        @RequestMapping("/hr-officeorder-receiver-single")
    public AppResponse hrOfficeorderReceiverSingle(@RequestBody HrOfficeOrderText data){
        return AppResponse.build(HttpStatus.OK).body(service.hrOfficeorderReceiverSingle(data));
    }

        @RequestMapping("/hr-officeorder-receiver-temp-list")
    public AppResponse hrOfficeorderReceiverTempList(@RequestBody List<HrOfficeorderReceiverTemp> data){
        return AppResponse.build(HttpStatus.OK).body(service.hrOfficeorderReceiverTempList(data));
    }

    //#API_SECTION#



} 
