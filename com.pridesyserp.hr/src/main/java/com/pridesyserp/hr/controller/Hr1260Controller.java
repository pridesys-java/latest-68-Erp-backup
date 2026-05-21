package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1260Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPensionAllowDed;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1260"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1260Controller extends BaseController {

    @Autowired
    HR1260Service service;

    @RequestMapping("/hr-pension-allow-ded")
    public AppResponse hrPensionAllowDed(@RequestBody HrPensionAllowDed data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionAllowDed(data));
    }

    //#API_SECTION#
}
