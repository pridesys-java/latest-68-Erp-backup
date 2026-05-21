
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1279Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuan
 */
@RestController
@RequestMapping(value = {"/hr/hr1279"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1279Controller extends BaseController{

     @Autowired
    HR1279Service service;

    @RequestMapping("/proc-generate-role")
    public AppResponse procGenerateRole(@RequestParam Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.procGenerateRole(params));
    }
}
