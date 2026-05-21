package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockDtl;
import com.pridesyserp.hr.jpa.entity.HrAttendanceLockMst;
import com.pridesyserp.hr.jpa.entity.PfOpeningDtl;
import com.pridesyserp.hr.jpa.entity.PfOpeningMst;
import com.pridesyserp.hr.service.PF1021Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;



@RestController(value = "Pf1021Controller")
@RequestMapping(value = {"/hr/pf1021"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pf1021Controller extends BaseController {

    @Autowired
    PF1021Service service;

    @RequestMapping("/save-pf-opening-mst")
    public AppResponse pfOpeningMstSingle(@RequestBody PfOpeningMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.pfOpeningMstSingle(data));
    }
    
        @RequestMapping("/remove-pf-opening-mst")
    public AppResponse delete(@RequestBody PfOpeningMst data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
    @RequestMapping("/remove-pf-opening-dtl")
    public AppResponse delete(@RequestBody List<PfOpeningDtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    
    @RequestMapping("/process-data")
    public AppResponse processData(@RequestBody PfOpeningMst data){
        return AppResponse.build(HttpStatus.OK).body(service.processData(data));
    }
    
    @RequestMapping("/process-check")
    public AppResponse processCheck(@RequestBody PfOpeningMst data){
        return AppResponse.build(HttpStatus.OK).body(service.processCheck(data));
    }
    
}
