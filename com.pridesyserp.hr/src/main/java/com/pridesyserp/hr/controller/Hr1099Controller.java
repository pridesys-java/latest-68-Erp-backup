/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.service.HR1099Service;
import java.util.List;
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
@RestController(value = "Hr1099Controller")
@RequestMapping(value = {"/hr/hr1099"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1099Controller extends BaseController {

    @Autowired
    HR1099Service service;

    @Autowired
    CoreFileService coreFileService;

    @RequestMapping("/save-increment")

    public AppResponse save(@RequestBody List<HrIncrement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveIncrement(dataList));
    }

//    @RequestMapping("/manual-increment-file-upload")
//    public AppResponse fileUpload(@RequestParam("status") String status,
//            @RequestParam("excel_file") MultipartFile excFile) {
//              List<Object> dataList;
//        try {
//            File file = FileUtils.multipartToFile(excFile);
//          dataList = coreFileService.readExcel(file);
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//        
//       
//
//        
//
//        return AppResponse.build(HttpStatus.OK).body("");
//        
//    }

    @RequestMapping("/proc-def-increment")

    public AppResponse processIncrement(@RequestBody List<HrIncrement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processIncrement(dataList));
    }

    @RequestMapping("/proc-mass-delete")

    public AppResponse processMassDelete(@RequestBody List<HrIncrement> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.processMassDelete(dataList));
    }
}
