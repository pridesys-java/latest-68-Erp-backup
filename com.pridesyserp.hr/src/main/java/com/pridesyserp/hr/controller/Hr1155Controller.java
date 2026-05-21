/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import com.pridesyserp.hr.service.HR1155Service;
import java.util.List;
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
@RestController(value = "Hr1155Controller")
@RequestMapping(value = {"/hr/hr1155"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1155Controller extends BaseController {

    @Autowired
    HR1155Service service;

    @RequestMapping("/proc-req-status-approval")
    public AppResponse processUpdateData(@RequestBody List<HrAttnReq> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processApproval(dataList));
    }
    
    @RequestMapping("/proc-req-status-update")
    public AppResponse createCheque(
            @RequestParam(name = "ATTN_REQ_NO", required = false) Long attnreqNo,
            @RequestParam(name = "STATUS_NO", required = false) Long statusNo,
            @RequestParam(name = "REMARKS", required = false) String remarks,
            @RequestParam(name = "EMP_NO", required = false) Long empNo,
            @RequestParam(name = "BU_NO", required = false) Long buNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.processUpdateData(attnreqNo, statusNo, remarks, empNo,
                buNo));

    }

}
