package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1710Service;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author masum
 */
@RestController
@RequestMapping(value = {"/gr/report"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1710Controller extends BaseController {

    @Autowired
    private GR1710Service gr1710service;

    @RequestMapping(value = "/gr1710")
    public AppResponse getProductionPlanRegister(@RequestBody Map<String, Object> params) throws Exception {

        return gr1710service.getProductionPlanRegister(params);

    }

    @RequestMapping(value = "/GR_1710/po-details")
    public AppResponse getPoDetails(@RequestBody Map<String, Object> params) throws Exception {

        return gr1710service.getPoDetails(params);

    } 
    
}
