package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1129Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrHsCode;

@RestController
@RequestMapping(value = {"/gr/gr1129"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1129Controller extends BaseController {

    @Autowired
    GR1129Service service;

    @RequestMapping("/gr_hs_code")
    public AppResponse gr_hs_code(@RequestBody List<GrHsCode> data) {
        return AppResponse.build(HttpStatus.OK).body(service.gr_hs_code(data));
    }

    @RequestMapping("/gr-hs-code-list")
    public AppResponse grHsCodeList(@RequestBody List<GrHsCode> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grHsCodeList(data));
    }

    @RequestMapping("/gr-hs-code-single")
    public AppResponse grHsCodeSingle(@RequestBody GrHsCode data) {
        return AppResponse.build(HttpStatus.OK).body(service.grHsCodeSingle(data));
    }

    //#API_SECTION#
}
