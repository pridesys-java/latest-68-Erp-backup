package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAdvReqApproval;
import com.pridesyserp.hr.service.HR1236Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPromtransreqApproval;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1236"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1236Controller extends BaseController {

    @Autowired
    HR1236Service service;

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrPromtransreqApproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }

    //#API_SECTION#
}
