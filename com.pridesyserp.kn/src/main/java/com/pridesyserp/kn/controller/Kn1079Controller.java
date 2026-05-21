package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.service.KN1079Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.KnTnatemplate;
import com.pridesyserp.kn.jpa.entity.KnTnausergroup;
import com.pridesyserp.kn.jpa.entity.KnTnaactivity;
import com.pridesyserp.kn.jpa.entity.KnTnaactivitygroup;
import com.pridesyserp.kn.jpa.entity.KnTnatemplateUser;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/kn/kn1079"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1079Controller extends BaseController {

    @Autowired
    KN1079Service service;

    @RequestMapping("/gr-tnatemplate")
    public AppResponse grTnatemplate(@RequestBody KnTnatemplate data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnatemplate(data));
    }

    @RequestMapping("/gr-tnausergroup-single")
    public AppResponse grTnausergroupSingle(@RequestBody KnTnausergroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnausergroupSingle(data));
    }

    @RequestMapping("/gr-tnaactivity-single")
    public AppResponse grTnaactivitySingle(@RequestBody KnTnaactivity data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitySingle(data));
    }

    @RequestMapping("/gr-tnaactivitygroup-single")
    public AppResponse grTnaactivitygroupSingle(@RequestBody KnTnaactivitygroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitygroupSingle(data));
    }

        @RequestMapping("/gr-tnatemplate-user-list")
    public AppResponse grTnatemplateUserList(@RequestBody List<KnTnatemplateUser> data){
        return AppResponse.build(HttpStatus.OK).body(service.grTnatemplateUserList(data));
    }

    //#API_SECTION#

}
