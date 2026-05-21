package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1218Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPensionElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollElePol;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1218"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1218Controller extends BaseController {

    @Autowired
    HR1218Service service;

    @RequestMapping("/save-pension-element-pol-mst")
    public AppResponse savePensionElementPolMst(@RequestBody HrPensionElementPolMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePensionElementPolMst(data));
    }

    @RequestMapping("/save-hr-pension-payroll-ele-pol")
    public AppResponse hrPensionPayrollElePol(@RequestBody List<HrPensionPayrollElePol> data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionPayrollElePol(data));
    }

    //#API_SECTION#
}
