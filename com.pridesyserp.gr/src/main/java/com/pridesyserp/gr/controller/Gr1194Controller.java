package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1194Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrLocalAgent;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1194"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1194Controller extends BaseController {

    @Autowired
    GR1194Service service;

    @RequestMapping("/gr-local-agent-single")
    public AppResponse grLocalAgentSingle(@RequestBody GrLocalAgent data) {
        return AppResponse.build(HttpStatus.OK).body(service.grLocalAgentSingle(data));
    }

    //#API_SECTION#
}
