package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1102Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.InItem;

@RestController
@RequestMapping(value = {"/gr/gr1102"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1102Controller extends BaseController {

    @Autowired
    GR1102Service service;

    @RequestMapping("/gr-initem-single")
    public AppResponse grInitemSingle(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.grInitemSingle(data));
    }

    //#API_SECTION#
}
