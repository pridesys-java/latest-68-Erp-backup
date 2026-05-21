package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1190Service;
import java.util.Map;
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
@RestController(value = "Hr1190Controller")
@RequestMapping(value = {"/hr/hr1190"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1190Controller extends BaseController{

    @Autowired
    HR1190Service service;

    @RequestMapping("/proc-hod-accept")
    public AppResponse procHodAccept(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procHodAccept(data));
    }

    @RequestMapping("/proc-hod-reject")
    public AppResponse procHodReject(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procHodReject(data));
    }
}
