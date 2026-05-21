
package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.dto.SaConfigurationsDto;
import com.pridesyserp.sa.jpa.entity.SaCustomAttr;
import com.pridesyserp.sa.jpa.entity.SaReportFormat;
import com.pridesyserp.sa.jpa.entity.SaReportServer;
import com.pridesyserp.sa.service.SA1006Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "Sa1006Controller")
@RequestMapping(value = {"/sa/sa1006"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1006Controller extends BaseController{
    
    @Autowired
    SA1006Service service;
    
    
    @RequestMapping("/update-saconfig")
    public AppResponse save(@RequestBody SaConfigurationsDto data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateSaConfig(data));
    }
    

    @RequestMapping("/save-sareportformat")
    public AppResponse saveReportFormat(@RequestBody List<SaReportFormat> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaReportFormat(data));
    }
    
   // @RequestMapping("/remove-sareportformat")
   // public AppResponse delete(@RequestBody Long id) {
   //     return AppResponse.build(HttpStatus.OK).body(service.delete(id));
   // }
    
    @RequestMapping("/save-sareportserver")
    public AppResponse saveReportServer(@RequestBody List<SaReportServer> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaReportServer(data));
    }
    
   // @RequestMapping("/remove-sareportserver")
   // public AppResponse delete2(@RequestBody Long id) {
   //     return AppResponse.build(HttpStatus.OK).body(service.delete2(id));
   // }
    
    @RequestMapping("/update-sacustomattr")
    public AppResponse save(@RequestBody SaCustomAttr data) {
        return AppResponse.build(HttpStatus.OK).body(service.updateSaCustomAttr(data));
    }
    
}


