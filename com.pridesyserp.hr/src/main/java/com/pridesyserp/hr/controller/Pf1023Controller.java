
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.PfAdvancePayment;
import com.pridesyserp.hr.service.PF1023Service;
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
@RestController(value = "Pf1023Controller")
@RequestMapping(value = {"/hr/pf1023"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pf1023Controller extends BaseController{
    
    @Autowired
    PF1023Service service;

    @RequestMapping("/save-advance-payment")
    public AppResponse saveAdvancePayment(@RequestBody PfAdvancePayment data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAdvancePayment(data));
    }
}
