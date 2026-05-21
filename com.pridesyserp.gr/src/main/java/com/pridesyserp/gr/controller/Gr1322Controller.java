package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1322Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/gr/report"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1322Controller extends BaseController {

    @Autowired
    private GR1322Service gr1322service;

    @RequestMapping(value = "/gr1322")
    public AppResponse getSampleRegisterForMerchandiser(@RequestBody Map<String, Object> params) throws Exception {

        return gr1322service.getSampleRegisterForMerchandiser(params);

    }

    //#API_SECTION#
}
