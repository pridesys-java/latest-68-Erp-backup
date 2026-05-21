package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.service.HR1245Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPrlCom;
import java.util.List;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1245"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1245Controller extends BaseController {

    @Autowired
    HR1245Service service;

    @RequestMapping("/save-prl-comm")
    public AppResponse savePrlComm(@RequestBody HrPrlCom data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePrlComm(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrPrlApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }
    //#API_SECTION#

}
