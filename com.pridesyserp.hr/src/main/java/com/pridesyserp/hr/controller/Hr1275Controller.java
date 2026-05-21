package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrJobNotice;
import com.pridesyserp.hr.service.HR1275Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrJobnoticedtlquotainfo;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrJobnoticedtledu;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
//#IMPORT_SECTION#

/**
 *
 * @author rajuan
 */
@RestController
@RequestMapping(value = {"/hr/hr1275"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1275Controller extends BaseController {

    @Autowired
    HR1275Service service;

    @RequestMapping("/save-job-notice")
    public AppResponse saveJobNotice(@RequestBody HrJobNotice data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveJobNotice(data));
    }

    @RequestMapping("/remove-job-notice")
    public AppResponse deleteJobNotice(@RequestBody HrJobNotice data) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteJobNotice(data));
    }

    @RequestMapping("/save-jobnoticedtl-quota")
    public AppResponse saveJobnoticedtlQuota(@RequestBody List<HrJobnoticedtlquotainfo> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveJobnoticedtlQuota(data));
    }

    @RequestMapping("/save-jobnoticedtl-education")
    public AppResponse saveJobnoticedtlEducation(@RequestBody List<HrJobnoticedtledu> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveJobnoticedtlEducation(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<SaAppsetApproval> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }

    //#API_SECTION#
}
