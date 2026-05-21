/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.BanglaTemplateService;
import com.pridesyserp.hr.service.HR1126Service;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Hr1126Controller")
@RequestMapping(value = {"/hr/hr1126"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1126Controller extends BaseController{

    @Autowired
    HR1126Service service;

    @Autowired
    BanglaTemplateService banglaTemplateService;

    @RequestMapping("/source-list-privilege")
    public AppResponse getSourcInfoPrivilege(@RequestBody HashMap<String,Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.getSourcInfoPrivilege(params));
    }

    @RequestMapping("/source-list-privilege-add")
    public AppResponse getSourcInfoPrivilegeAdd(@RequestBody HashMap<String,Object> params) {
        return AppResponse.build(HttpStatus.OK).body(banglaTemplateService.getSourcInfoPrivilegeAdd(params));
    }

    @RequestMapping("/source-list-privilege-update")
    public AppResponse getSourcInfoPrivilegeUpdate(@RequestBody HashMap<String,Object> params) {
        return AppResponse.build(HttpStatus.OK).body(banglaTemplateService.getSourcInfoPrivilegeUpdate(params));
    }
    
    @RequestMapping("/save-hr-editor-source")
    public AppResponse saveHrEditorSource(@RequestBody Map<String,Object> params) {
        return AppResponse.build(HttpStatus.OK).body(service.saveHrEditorSource(params));
    }

}
