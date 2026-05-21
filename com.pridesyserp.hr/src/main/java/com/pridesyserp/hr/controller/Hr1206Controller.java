package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrDisciplinaryCase;
import com.pridesyserp.hr.service.HR1206Service;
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
@RestController(value = "Hr1206Controller")
@RequestMapping(value = {"/hr/hr1206"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1206Controller extends BaseController {

    @Autowired
    HR1206Service service;

    @RequestMapping("/save-disciplinary-case")
    public AppResponse saveDisciplinaryCase(@RequestBody List<HrDisciplinaryCase> dataList) {

        return AppResponse.build(HttpStatus.OK).body(service.saveDisciplinaryCase(dataList));
    }
}
