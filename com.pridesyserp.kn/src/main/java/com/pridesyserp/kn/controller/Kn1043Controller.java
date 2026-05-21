
package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.GrAccColorsizeCode;
import com.pridesyserp.kn.service.KN1043Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@RestController
@RequestMapping(value = {"/kn/kn1043"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1043Controller extends BaseController{
    
    @Autowired
    KN1043Service service;
    
    @RequestMapping("/gr-acc-colorsize-code-list")
    public AppResponse save(@RequestBody List<GrAccColorsizeCode> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    
}
