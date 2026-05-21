package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1211Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrQtn;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1211"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1211Controller extends BaseController {

    @Autowired
    GR1211Service service;

    @RequestMapping("/gr-qtn-single")
    public AppResponse grQtnSingle(@RequestBody GrQtn data) {
        return AppResponse.build(HttpStatus.OK).body(service.grQtnSingle(data));
    }
    
    @RequestMapping("/save-gr-qtn")
    public AppResponse saveGrQtn(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveGrQtn(data));
    }
}
