package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.in.jpa.entity.InTrnadj;
import com.pridesyserp.in.jpa.entity.InTrndtladj;
import com.pridesyserp.in.service.IN1317Service;

@RestController
@RequestMapping(value = {"/in/in1317"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1317Controller extends BaseController {

    @Autowired
    IN1317Service service;
    

    @RequestMapping("/in-trnadj-single")
    public AppResponse inTrnadjSingle(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inTrnadjSingle(data));
    }
    
    @RequestMapping("/remove-mst")
    public AppResponse removeMaster(@RequestBody InTrnadj params) {
        return  service.removeMaster(params);
    }

    @RequestMapping("/remove-dtl")
    public AppResponse removeDtl(@RequestBody InTrndtladj params) {
        return service.removeDtl(params);
    }

    //#API_SECTION#
}
