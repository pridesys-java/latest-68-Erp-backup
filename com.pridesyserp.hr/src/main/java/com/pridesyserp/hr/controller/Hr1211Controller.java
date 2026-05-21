package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1211Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPensionElement;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1211"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1211Controller extends BaseController {

    @Autowired
    HR1211Service service;

    @RequestMapping("/save-hrpensionelement")
    public AppResponse hrPensionElement(@RequestBody List<HrPensionElement> data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionElement(data));
    }

    //#API_SECTION#
}
