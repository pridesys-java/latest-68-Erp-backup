package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1280Service;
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
 * @author Asif Ahmed on 18-Jul-2022
 */
@RestController(value = "Hr1280Controller")
@RequestMapping(value = {"/hr/hr1280"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1280Controller extends BaseController {

    @Autowired
    HR1280Service service;

    @RequestMapping("/proc-final-selection-upload")
    public AppResponse procAppinterviewUpload(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procAppinterviewUpload(params));
    }

}
