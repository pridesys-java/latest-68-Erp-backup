package com.pridesyserp.ap.controller;

import com.pridesyserp.ap.service.AP1002Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.ap.jpa.entity.AcBudget;
//#IMPORT_SECTION#

/**
 *
 * @author rajuan
 */
@RestController(value = "Ap1002Controller")
@RequestMapping(value = {"/ap/ap1002"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Ap1002Controller extends BaseController {

    @Autowired
    AP1002Service service;

    @RequestMapping("/func-get-api-json")
    public String getApiJson(@RequestBody Map<String, Object> params) {
        return service.getApiJson(params);
    }

    @RequestMapping("/get-formatted-api-json")
    public AppResponse formatApiJson(@RequestBody Map<String, Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.formatApiJson(params));
    }
    
    @RequestMapping("/save-budget")
    public AppResponse saveBudget(@RequestBody AcBudget data){
        return AppResponse.build(HttpStatus.OK).body(service.saveBudget(data));
    }
    //#API_SECTION#

}
