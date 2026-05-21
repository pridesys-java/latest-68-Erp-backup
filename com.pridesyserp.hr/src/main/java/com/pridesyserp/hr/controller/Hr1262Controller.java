package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1262Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrNocApproval;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1262"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1262Controller extends BaseController {

    @Autowired
    HR1262Service service;

    @RequestMapping("/save-noc-approval")
    public AppResponse saveNocApproval(@RequestBody List<HrNocApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveNocApproval(data));
    }

    @RequestMapping("/hr-noc-approval-list")
    public AppResponse hrNocApprovalList(@RequestBody List<HrNocApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrNocApprovalList(data));
    }

    //#API_SECTION#
}
