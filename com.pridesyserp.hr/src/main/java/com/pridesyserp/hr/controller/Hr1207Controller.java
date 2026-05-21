package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrSpecialAwardSetup;
import com.pridesyserp.hr.service.HR1207Service;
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
@RestController(value = "Hr1207Controller")
@RequestMapping(value = {"/hr/hr1207"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1207Controller extends BaseController {

    @Autowired
    HR1207Service service;

    @RequestMapping("/save-special-award-setup")
    public AppResponse saveSpecialAwardSetup(@RequestBody List<HrSpecialAwardSetup> data) {

        return AppResponse.build(HttpStatus.OK).body(service.saveSpecialAwardSetup(data));
    }
}
