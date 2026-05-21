package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1278Service;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuan
 */
@RestController
@RequestMapping(value = {"/hr/hr1278"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1278Controller extends BaseController {

    @Autowired
    HR1278Service service;

    @RequestMapping("/proc-verify-reject")
    public AppResponse procVerifyReject(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procVerifyReject(params));
    }
    
    @RequestMapping("/func-appinfo-with-url")
    public AppResponse getFuncData(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        return AppResponse.build(HttpStatus.OK).body(service.getFuncData(params, request));
    }
}
