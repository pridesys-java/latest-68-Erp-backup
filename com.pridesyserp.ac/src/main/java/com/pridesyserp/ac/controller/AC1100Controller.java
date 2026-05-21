package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcProcesscost;
import com.pridesyserp.ac.service.AC1100Service;
import com.pridesyserp.core.model.AppResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author Md. Meher Dewan
 */

@RestController(value = "Ac1100Controller")
@RequestMapping(value = {"/ac/ac1100"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1100Controller extends BaseController{
    
    @Autowired
    AC1100Service ac1100Service;

    @RequestMapping("/save-process-cost")
    public AppResponse savePamentAdvice(@RequestBody Map<String, Object> request) {
        return AppResponse.build(HttpStatus.OK).body(ac1100Service.saveProcessCost(request));
    }
    
    @RequestMapping("/delete-process-cost")
    public AppResponse deletePamentAdvice(@RequestParam("PROCESSCOST_NO") Long processCostNo) {
        return AppResponse.build(HttpStatus.OK).body(ac1100Service.deleteProcessCost(processCostNo));
    }
    
    @RequestMapping("/delete-process-cost-dtl")
    public AppResponse deletePamentAdviceDtl(@RequestParam("PROCESSCOSTDTL_NO") Long processCostDtlNo) {
        return AppResponse.build(HttpStatus.OK).body(ac1100Service.deleteProcessCostDtl(processCostDtlNo));
    }
    
    
}
