
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1198Service;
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
@RestController(value = "Hr1198Controller")
@RequestMapping(value = {"/hr/hr1198"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1198Controller extends BaseController{
    
    @Autowired
    HR1198Service service;
    
    @RequestMapping("/proc-commitment-submit")
    public AppResponse procCommitmentSubmit(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procCommitmentSubmit(data));
    }
}
