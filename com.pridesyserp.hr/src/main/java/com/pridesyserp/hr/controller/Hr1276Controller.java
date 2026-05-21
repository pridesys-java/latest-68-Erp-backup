package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAppInterview;
import com.pridesyserp.hr.jpa.entity.HrAppInterviewUpload;
import com.pridesyserp.hr.service.HR1276Service;
import java.util.List;
import java.util.Map;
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
@RestController(value = "Hr1276Controller")
@RequestMapping(value = {"/hr/hr1276"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1276Controller extends BaseController {

    @Autowired
    HR1276Service service;

    @RequestMapping("/save-app-interview")
    public AppResponse saveAppInterview(@RequestBody List<HrAppInterview> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppInterview(dataList));
    }

    @RequestMapping("/save-app-interview-temp")
    public AppResponse saveAppInterviewTemp(@RequestBody List<HrAppInterviewUpload> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveAppInterviewTempData(dataList));
    }

    @RequestMapping("/proc-pass-reject")
    public AppResponse procPassReject(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procPassReject(params));
    }

    @RequestMapping("/proc-appinterview-upload")
    public AppResponse procAppinterviewUpload(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procAppinterviewUpload(params));
    }

//    
//    @RequestMapping("/applicant-mark-file-upload-valid")
//    public AppResponse readFileAndSaveValidData(@RequestBody Map<String, Object> params) {
//        return AppResponse.build(HttpStatus.OK).body(service.procPassReject(params));
//    }
}
