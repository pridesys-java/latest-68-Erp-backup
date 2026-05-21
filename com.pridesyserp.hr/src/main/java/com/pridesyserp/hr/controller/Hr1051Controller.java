package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAppInterview;
import com.pridesyserp.hr.jpa.entity.HrExamCenterAllot;
import com.pridesyserp.hr.jpa.entity.HrInterview;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.service.HR1051Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuan
 */
@RestController(value = "Hr1051Controller")
@RequestMapping(value = {"/hr/hr1051"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1051Controller extends BaseController {

    @Autowired
    HR1051Service service;

    @RequestMapping("/save-interview")
    public AppResponse saveInterview(@RequestBody List<HrInterview> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInterview(dataList));
    }

    @RequestMapping("/save-app-interview")
    public AppResponse saveAppInterview(@RequestBody List<HrAppInterview> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppInterview(dataList));
    }

    @RequestMapping("/save-exam-center-allotment")
    public AppResponse saveExamCenterAllotment(@RequestBody List<HrExamCenterAllot> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveExamCenterAllotment(dataList));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<SaAppsetApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }

}
