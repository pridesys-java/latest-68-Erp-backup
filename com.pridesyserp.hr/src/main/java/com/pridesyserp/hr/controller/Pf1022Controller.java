
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.PfCollection;
import com.pridesyserp.hr.service.PF1022Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author rajuan
 */
@RestController(value = "Pf1022Controller")
@RequestMapping(value = {"/hr/pf1022"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Pf1022Controller extends BaseController{
    
    @Autowired
    PF1022Service service;

    @RequestMapping("/save-collection")
    public AppResponse saveCollection(@RequestBody PfCollection data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCollection(data));
    }
    
        @RequestMapping("/pf-collection-single")
    public AppResponse pfCollectionSingle(@RequestBody PfCollection data){
        return AppResponse.build(HttpStatus.OK).body(service.pfCollectionSingle(data));
    }
}
