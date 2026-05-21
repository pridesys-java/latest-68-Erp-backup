package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1023Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.PfAdvancePayment;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1023"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1023Controller extends BaseController {

    @Autowired
    HR1023Service service;

    @RequestMapping("/pf-advance-payment")
    public AppResponse pfAdvancePayment(@RequestBody PfAdvancePayment data) {
        return AppResponse.build(HttpStatus.OK).body(service.pfAdvancePayment(data));
    }

    //#API_SECTION#
}
