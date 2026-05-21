package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrEmp1208;
import com.pridesyserp.hr.jpa.entity.HrSpAward;
import com.pridesyserp.hr.service.HR1208Service;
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
 * @author masum
 */
@RestController(value = "Hr1208Controller")
@RequestMapping(value = {"/hr/hr1208"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1208Controller extends BaseController {

    @Autowired
    HR1208Service service;

    @RequestMapping("/generated-special-award")
    public AppResponse generatedSpecialAward(@RequestBody List<HrEmp1208> data) {
        return AppResponse.build(HttpStatus.OK).body(service.generatedSpecialAward(data));
    }

    @RequestMapping("/delete-special-award")
    public AppResponse deleteSpecialAward(@RequestBody List<HrSpAward> data) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteSpecialAward(data));
    }

    @RequestMapping("/update-special-award")
    public AppResponse updateSpecialAward(@RequestBody List<HrSpAward> data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateSpecialAward(data));
    }

}
