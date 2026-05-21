package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.gr.service.GR1118Service; 
import java.util.List; 
import java.util.Map; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.gr.jpa.entity.GrOurRef;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/gr/gr1118"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1118Controller extends BaseController{

    @Autowired
    GR1118Service service;

        @RequestMapping("/gr-our-ref-list")
    public AppResponse grOurRefList(@RequestBody List<GrOurRef> data){
        return AppResponse.build(HttpStatus.OK).body(service.grOurRefList(data));
    }

    //#API_SECTION#

} 
