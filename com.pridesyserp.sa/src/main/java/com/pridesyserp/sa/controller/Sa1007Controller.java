/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.jpa.entity.SaCompRepfooter;
import com.pridesyserp.sa.jpa.entity.SaSubMenu;
import com.pridesyserp.sa.service.SA1007Service;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "Sa1007Controller")
@RequestMapping(value = {"/sa/sa1007"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1007Controller extends BaseController {

    @Autowired
    SA1007Service service;

    @RequestMapping("/save-menu-items")
    public AppResponse save(@RequestBody List<Map<String, Object>> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSaSubMenu(data));
    }

    @RequestMapping("/save-menu-items-report-footer")
    public AppResponse saveReportFooter(@RequestBody List<Map<String, Object>> reportFooters) {
        return AppResponse.build(HttpStatus.OK).body(service.saveReportFooterInfo(reportFooters));
    }
   
    @RequestMapping("/remove-menu-item")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
    @RequestMapping("/remove-menu-items-report")
    public AppResponse deleteMenuItemReportFooter(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.deleteMenuItemReportFooter(id));
    }

//    @RequestMapping("/remove-menu-items-report")
//    public AppResponse deleteMenuItemReportFooter(@RequestParam("FOOTER_REPORT_ID") Long FOOTER_REPORT_ID) {
//        return AppResponse.build(HttpStatus.OK).body(service.deleteMenuItemReportFooter(FOOTER_REPORT_ID));
//    }

}
