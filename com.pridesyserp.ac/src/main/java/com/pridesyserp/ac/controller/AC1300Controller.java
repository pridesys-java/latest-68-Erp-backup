package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1300Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Md. Meher dewan
 */

@RestController(value = "Ac1300Controller")
@RequestMapping(value = {"/ac/ac1300"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1300Controller extends BaseController{
    
    @Autowired
    AC1300Service ac1300Service;

    @RequestMapping("/save-approval")
    public AppResponse saveApproval(@RequestBody Map<String, Object> jsonRequest) {
        return AppResponse.build(HttpStatus.OK).body(ac1300Service.saveApproval(jsonRequest));
    }
    
    
    
}
