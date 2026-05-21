package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaAppset;
import com.pridesyserp.sa.jpa.entity.SaAppsetdtl;
import com.pridesyserp.sa.service.SA1046Service;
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
 * @author rajuan
 */
@RestController(value = "Sa1046Controller")
@RequestMapping(value = {"/sa/sa1046"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1046Controller {

    @Autowired
    SA1046Service service;

    @RequestMapping("/save-approval-setup")
    public AppResponse saveMaster(@RequestBody SaAppset master) {
        return AppResponse.build(HttpStatus.OK).body(service.saveMaster(master));
    }
    
    @RequestMapping("/save-approvaldtl-setup")
    public AppResponse saveChild(@RequestBody SaAppsetdtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveChild(data));
    }

    @RequestMapping("/delete-approval-setup")
    public AppResponse deleteMaster(@RequestParam("APPSET_NO") Long appsetNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMaster(appsetNo));
    }
    
    @RequestMapping("/delete-approvaldtl-setup")
    public AppResponse deleteChild(@RequestParam("APPSETDTL_NO") Long appsetdtlNo) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteChild(appsetdtlNo));
    }
    
    @RequestMapping("/proc-create-bu")
    public AppResponse procCreateBu(@RequestBody SaAppset data) {
        return AppResponse.build(HttpStatus.OK).body(service.procCreateBu(data));
    }

}
