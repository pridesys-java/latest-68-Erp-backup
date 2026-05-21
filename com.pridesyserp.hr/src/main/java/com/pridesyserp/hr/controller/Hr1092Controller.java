/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1092Dto;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbalMst;
import com.pridesyserp.hr.service.HR1092Service;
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
@RestController(value = "Hr1092Controller")
@RequestMapping(value = {"/hr/hr1092"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1092Controller extends BaseController {    
    @Autowired
    HR1092Service service;

    @RequestMapping("/save-earn-leave")
    public AppResponse saveAttnExceptionMst(@RequestBody HrLeaveopbalMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveLeaveopbalMst(data));
    }    
    
       
    @RequestMapping("/remove-earn-leave")
    public AppResponse delete(@RequestParam("MST_TRAN_NO") Long mstNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(mstNo));
    }
  
    
    @RequestMapping("/get-earn-leave")
    public AppResponse saveAllowdedExcp(@RequestBody List<HR1092Dto> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procGetEl(data));
    }
    
}
