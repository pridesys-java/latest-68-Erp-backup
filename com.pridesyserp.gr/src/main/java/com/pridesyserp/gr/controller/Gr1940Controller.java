package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1940Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.GrCommPo;
import com.pridesyserp.gr.jpa.entity.GrCommPodtl;
import com.pridesyserp.gr.jpa.entity.GrCommPosizedtl;

@RestController
@RequestMapping(value = {"/gr/gr1940"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1940Controller extends BaseController {

    @Autowired
    GR1940Service service;

    @RequestMapping("/gr-comm-podtl-single")
    public AppResponse grCommPodtlSingle(@RequestBody GrCommPodtl data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCommPodtlSingle(data));
    }

    @RequestMapping("/gr-comm-po-single")
    public AppResponse grCommPoSingle(@RequestBody GrCommPo data) {
        return AppResponse.build(HttpStatus.OK).body(service.grCommPoSingle(data));
    }

        @RequestMapping("/gr-comm-posizedtl-list")
    public AppResponse grCommPosizedtlList(@RequestBody List<GrCommPosizedtl> data){
        return AppResponse.build(HttpStatus.OK).body(service.grCommPosizedtlList(data));
    }
        
        @RequestMapping("/save-gr-comm-po")
        public AppResponse saveGrCommPo(@RequestBody Map<String, Object> data) {
            return AppResponse.build(HttpStatus.OK).body(service.saveGrCommPo(data));
        }

}
