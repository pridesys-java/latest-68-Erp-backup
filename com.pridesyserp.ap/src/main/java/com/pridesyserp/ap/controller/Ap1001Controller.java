package com.pridesyserp.ap.controller;

import com.pridesyserp.ap.jpa.entity.ApCommobj;
import com.pridesyserp.ap.jpa.entity.ApSubmenucommobj;
import com.pridesyserp.ap.service.AP1001Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.ap.jpa.entity.ApSubmenuobj;
import com.pridesyserp.ap.jpa.entity.ApSubmenuscript;
import java.util.List;
//#IMPORT_SECTION#

/**
 *
 * @author rajuan
 */
@RestController(value = "Ap1001Controller")
@RequestMapping(value = {"/ap/ap1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Ap1001Controller extends BaseController {

    @Autowired
    AP1001Service service;

    @RequestMapping("/func-get-api-json")
    public String getApiJson(@RequestBody Map<String, Object> params) {
        return service.getApiJson(params);
    }
    
    @RequestMapping("/func-get-common-object-api-json")
    public String getCommonObjectApiJson(@RequestBody Map<String, Object> params) {
        return service.getCommonObjectApiJson(params);
    }
    
    @RequestMapping("/save-ap-submenu-single")
    public AppResponse saveApSubmenuSingle(@RequestBody ApSubmenuobj data){
        return AppResponse.build(HttpStatus.OK).body(service.saveApSubmenuSingle(data));
    }
    
    @RequestMapping("/save-ap-submenu-process")
    public AppResponse apSubmenuProcess(@RequestBody ApSubmenuobj data){
        return AppResponse.build(HttpStatus.OK).body(service.apSubmenuProcess(data));
    }
    
    @RequestMapping("/save-common-object")
    public AppResponse saveCommonObject(@RequestBody List<ApCommobj> dataList){
        return AppResponse.build(HttpStatus.OK).body(service.saveCommonObject(dataList));
    }
    
    @RequestMapping("/save-common-submenu-object")
    public AppResponse saveCommonSubmenuObject(@RequestBody ApSubmenucommobj data){
        return AppResponse.build(HttpStatus.OK).body(service.saveCommonSubmenuObject(data));
    }
    
    @RequestMapping("/process-common-submenu-object")
    public AppResponse processCommonSubmenuObject(@RequestBody ApCommobj data){
        return AppResponse.build(HttpStatus.OK).body(service.processCommonSubmenuObject(data));
    }
    
    @RequestMapping("/save-submenu-script")
    public AppResponse saveSubmenuScript(@RequestBody ApSubmenuscript data){
        return AppResponse.build(HttpStatus.OK).body(service.saveSubmenuScript(data));
    }
    
    
    //#API_SECTION#

    
//    @RequestMapping("/save-get-common-object-api-json")
//    public String getCommonObjectApiJson(@RequestBody Map<String, Object> params) {
//        return service.getCommonObjectApiJson(params);
//    }
}
