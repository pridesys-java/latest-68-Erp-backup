package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.PF1030Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.PfFinalSetPayMst;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/pf1030"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pf1030Controller extends BaseController {

    @Autowired
    PF1030Service service;

    @RequestMapping("/pf-final-set-pay-mst")
    public AppResponse pfFinalSetPayMst(@RequestBody PfFinalSetPayMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.pfFinalSetPayMst(data));
    }

    //#API_SECTION#
}
