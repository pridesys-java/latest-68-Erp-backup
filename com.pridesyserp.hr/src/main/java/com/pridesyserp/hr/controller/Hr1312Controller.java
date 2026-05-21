package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.service.HR1312Service;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1312"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1312Controller extends BaseController {

    @Autowired
    HR1312Service service;

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<SaAppsetApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }

}
