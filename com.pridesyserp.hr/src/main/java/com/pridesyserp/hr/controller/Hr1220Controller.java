package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrIncomeTaxChallan;
import com.pridesyserp.hr.service.HR1219Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPensionBank;
import com.pridesyserp.hr.service.HR1220Service;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1220"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1220Controller extends BaseController {

    @Autowired
    HR1220Service service;

    @RequestMapping("/save-income-tax-challan")
    public AppResponse hrPensionBank(@RequestBody List<HrIncomeTaxChallan> data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrIncomeTax(data));
    }

    //#API_SECTION#
}
