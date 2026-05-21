/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.ac.service.AC1131Service;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AC1131Controller")
@RequestMapping(value = {"/ac/ac1131"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1131Controller  {
    
    @Autowired
    AC1131Service service;

   
    @RequestMapping("/proc-approve-req")
    public AppResponse createCheque(
            @RequestParam(name = "MONEYREQ_NO", required = false) Long moneyreqNo,
            @RequestParam(name = "APPSET_NO", required = false) Long appsetrNo,
            @RequestParam(name = "STATUS_NO", required = false) Double statusNo,
            @RequestParam(name = "REQ_FROM", required = false) Long reqFrom,
            @RequestParam(name = "GROUP_FLAG", required = false) Long groupFlag,
            @RequestParam(name = "REMARKS", required = false) String remarks,
            @RequestParam(name = "GRAND_TOTAL", required = false) Double grandTotal,
            @RequestParam(name = "APPROVED_AMT", required = false) Long approvedAmt,
            @RequestParam(name = "COMPANY_NO", required = false) Long companyNo
            
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.procApproveReq(moneyreqNo, appsetrNo, statusNo, reqFrom,
                groupFlag, remarks, grandTotal, approvedAmt, companyNo));

    }
}
