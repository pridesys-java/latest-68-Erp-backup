package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrBookingterms;
import com.pridesyserp.gr.service.GR1326Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrBookingtermstemplate;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1326"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1326Controller extends BaseController {

    @Autowired
    GR1326Service service;

    @RequestMapping("/gr-bookingtermstemplate-single")
    public AppResponse grBookingtermstemplateSingle(@RequestBody GrBookingtermstemplate data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBookingtermstemplateSingle(data));
    }

    @RequestMapping("/gr-bookingterms-list")
    public AppResponse grBookingtermsList(@RequestBody List<GrBookingterms> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBookingtermsList(data));
    }

    //#API_SECTION#
}
