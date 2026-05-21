/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Appset;
import com.pridesyserp.ac.model.AppsetDtl;
import com.pridesyserp.ac.model.Appuser;
import com.pridesyserp.ac.service.AC1290Service;
import com.pridesyserp.core.model.AppResponse;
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
@RestController(value = "AC1290Controller")
@RequestMapping(value = {"/ac/ac1290"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1290Controller {

    @Autowired
    AC1290Service service;

    @RequestMapping("/save-adj-approval")
    public AppResponse saveAppset(@RequestBody Appset data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppset(data));
    }

    @RequestMapping("/save-adj-approval-dtl")
    public AppResponse saveAppsetDtl(@RequestBody AppsetDtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppsetDtl(data));
    }

//     @RequestMapping("/remove-money-payment")
//    public AppResponse delete(@RequestParam("MONEYPAY_NO") Long moneyPayNo) {
//        return AppResponse.build(HttpStatus.OK).body(service.deleteMoneyReq(moneyPayNo));
//    }
//    
//    
    @RequestMapping("/proc-create-new-bu")
    public AppResponse procCreateNewBu(
            @RequestParam(name = "APPSET_NO", required = false) Long appsetNo,
            @RequestParam(name = "BU_NAME", required = false) String buName,
            @RequestParam(name = "BU_NO", required = false) Long buNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.procCreateNewBu(appsetNo, buName, buNo));
    }

    @RequestMapping("/proc-copy-user")
    public AppResponse procCopyUser(
            @RequestParam(name = "OPEN_LOV", required = false) Long openlov,
            @RequestParam(name = "COPY_USER_NO", required = false) Long copyUserno,
            @RequestParam(name = "USER_NO", required = false) Long userno
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.procCopyUser(openlov, copyUserno, userno));
    }

    @RequestMapping("/save-app-user-list")
    public AppResponse save(@RequestBody List<Appuser> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppuserList(dataList));
    }

    @RequestMapping("/remove-adj-approval")
    public AppResponse delete(@RequestParam("APPSET_NO") Long appsetNo) {
        return AppResponse.build(HttpStatus.OK).body(service.appsetDelete(appsetNo));
    }

    @RequestMapping("/remove-adj-approval-dtl")
    public AppResponse deleteDtl(@RequestParam("APPSETDTL_NO") Long appsetDtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.appsetDeleteDtl(appsetDtlNo));
    }

}
