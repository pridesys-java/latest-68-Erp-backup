package com.pridesyserp.ac.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.ac.service.GR1022Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.ac.jpa.entity.SlNegotiation;
import com.pridesyserp.ac.jpa.entity.SlRealizedDiscountHead;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/ac/gr1022"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1022Controller extends BaseController {

    @Autowired
    GR1022Service service;

    @RequestMapping("/gr-export-realization-gmt-single")
    public AppResponse grExportRealizationGmtSingle(@RequestBody SlNegotiation data) {
        return AppResponse.build(HttpStatus.OK).body(service.grExportRealizationGmtSingle(data));
    }

    @RequestMapping("/sl-realized-discount-head-list")
    public AppResponse slRealizedDiscountHeadList(@RequestBody List<SlRealizedDiscountHead> data) {
        return AppResponse.build(HttpStatus.OK).body(service.slRealizedDiscountHeadList(data));
    }

    //#API_SECTION#
}
