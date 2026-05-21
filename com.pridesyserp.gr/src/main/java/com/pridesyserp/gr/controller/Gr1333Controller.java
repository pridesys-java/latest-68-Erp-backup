package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1333Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrTnatemplate;
import com.pridesyserp.gr.jpa.entity.GrTnausergroup;
import com.pridesyserp.gr.jpa.entity.GrTnaactivity;
import com.pridesyserp.gr.jpa.entity.GrTnaactivitygroup;
import com.pridesyserp.gr.jpa.entity.GrTnatemplateUser;


@RestController
@RequestMapping(value = {"/gr/gr1333"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1333Controller extends BaseController {

    @Autowired
    GR1333Service service;

    @RequestMapping("/gr-tnatemplate")
    public AppResponse grTnatemplate(@RequestBody GrTnatemplate data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnatemplate(data));
    }

    @RequestMapping("/gr-tnausergroup-single")
    public AppResponse grTnausergroupSingle(@RequestBody GrTnausergroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnausergroupSingle(data));
    }

    @RequestMapping("/gr-tnaactivity-single")
    public AppResponse grTnaactivitySingle(@RequestBody GrTnaactivity data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitySingle(data));
    }

    @RequestMapping("/gr-tnaactivitygroup-single")
    public AppResponse grTnaactivitygroupSingle(@RequestBody GrTnaactivitygroup data) {
        return AppResponse.build(HttpStatus.OK).body(service.grTnaactivitygroupSingle(data));
    }

        @RequestMapping("/gr-tnatemplate-user-list")
    public AppResponse grTnatemplateUserList(@RequestBody List<GrTnatemplateUser> data){
        return AppResponse.build(HttpStatus.OK).body(service.grTnatemplateUserList(data));
    }

    //#API_SECTION#

}
