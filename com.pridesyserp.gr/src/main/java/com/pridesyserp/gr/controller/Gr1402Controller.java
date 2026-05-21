package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1402Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrSmp;
import com.pridesyserp.gr.jpa.entity.GrSmpsize;
import com.pridesyserp.gr.jpa.entity.GrSmptrims;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1402"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1402Controller extends BaseController {

    @Autowired
    GR1402Service service;

    @RequestMapping("/gr-sample-entry-single")
    public AppResponse grSampleEntrySingle(@RequestBody GrSmp data) {
        return AppResponse.build(HttpStatus.OK).body(service.grSampleEntrySingle(data));
    }

    @RequestMapping("/gr-smpsize-list")
    public AppResponse grSmpsizeList(@RequestBody List<GrSmpsize> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grSmpsizeList(data));
    }

    @RequestMapping("/gr-smptrims-list")
    public AppResponse grSmptrimsList(@RequestBody List<GrSmptrims> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grSmptrimsList(data));
    }

    //#API_SECTION#
}
