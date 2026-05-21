package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAppInfoCom;
import com.pridesyserp.hr.jpa.entity.HrAppinfoComMember;
import com.pridesyserp.hr.service.HR1277Service;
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
@RestController
@RequestMapping(value = {"/hr/hr1277"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1277Controller extends BaseController {

    @Autowired
    HR1277Service service;

    @RequestMapping("/save-committee")
    public AppResponse saveCommittee(@RequestBody List<HrAppInfoCom> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCommittee(dataList));
    }

    @RequestMapping("/save-committee-member")
    public AppResponse saveCommitteeMember(@RequestBody List<HrAppinfoComMember> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCommitteeMember(dataList));
    }
}
