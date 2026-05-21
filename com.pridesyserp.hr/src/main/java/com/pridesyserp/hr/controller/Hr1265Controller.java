package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1265Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrSelGrd;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/hr/hr1265"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1265Controller extends BaseController {

    @Autowired
    HR1265Service service;

    @RequestMapping("/save-grade")
    public AppResponse saveGrade(@RequestBody HrSelGrd data){
        return AppResponse.build(HttpStatus.OK).body(service.saveGrade(data));
    }
    //#API_SECTION#

}
