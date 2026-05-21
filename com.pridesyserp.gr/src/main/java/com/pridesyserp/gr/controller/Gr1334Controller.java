package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1334Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrTnajob;
import com.pridesyserp.gr.jpa.entity.GrTnajobdtl;
import com.pridesyserp.gr.jpa.entity.GrTnaitemdtl;
import com.pridesyserp.gr.jpa.entity.GrTnauser;

@RestController
@RequestMapping(value = {"/gr/gr1334"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1334Controller extends BaseController {

    @Autowired
    GR1334Service service;

    @RequestMapping("/gr-tnajob-single")
    public AppResponse grTnajobSingle(@RequestBody GrTnajob data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnajobSingle(data));
    }

    @RequestMapping("/gr-tnajobdtl-single")
    public AppResponse grTnajobdtlSingle(@RequestBody GrTnajobdtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnajobdtlSingle(data));
    }

    @RequestMapping("/gr-tnaitemdtl-single")
    public AppResponse grTnaitemdtlSingle(@RequestBody GrTnaitemdtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaitemdtlSingle(data));
    }

    @RequestMapping("/gr-tnaitemdtl-list")
    public AppResponse grTnaitemdtlList(@RequestBody List<GrTnaitemdtl> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaitemdtlList(data));
    }

    @RequestMapping("/gr-tna-user-list")
    public AppResponse grTnaUserList(@RequestBody List<GrTnauser> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaUserList(data));
    }

    //#API_SECTION#
}
