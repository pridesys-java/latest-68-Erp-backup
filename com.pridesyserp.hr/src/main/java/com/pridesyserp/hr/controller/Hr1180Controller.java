package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrAitPol;
import com.pridesyserp.hr.jpa.entity.HrAitPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.service.HR1180Service;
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
@RestController(value = "Hr1180Controller")
@RequestMapping(value = {"/hr/hr1180"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1180Controller extends BaseController {

    @Autowired
    HR1180Service service;

    @RequestMapping("/save-payroll-element-policy-1180")
    public AppResponse save(@RequestBody HrElementPolMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/remove-ait-pol-dtl")
    public AppResponse removeAitPolDtl(@RequestBody HrAitPolDtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.removeAitPolDtl(data));
    }

    @RequestMapping("/remove-ait-pol")
    public AppResponse removeAitPol(@RequestBody HrAitPol data) {
        return AppResponse.build(HttpStatus.OK).body(service.removeAitPol(data));
    }

    @RequestMapping("/remove-element-pol-dtl")
    public AppResponse removeElementPolDtl(@RequestBody HrElementPolDtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.removeElementPolDtl(data));
    }

    @RequestMapping("/remove-element-pol-master")
    public AppResponse removeElementPolMaster(@RequestBody HrElementPolMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.removeElementPolMaster(data));
    }
}
