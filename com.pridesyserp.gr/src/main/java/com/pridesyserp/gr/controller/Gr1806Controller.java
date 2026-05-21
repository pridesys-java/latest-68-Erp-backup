/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrImport;
import com.pridesyserp.gr.jpa.entity.GrImportaddicol;
import com.pridesyserp.gr.jpa.entity.GrImportaddicolhead;
import com.pridesyserp.gr.jpa.entity.GrPiDiscount;
import com.pridesyserp.gr.service.GR1806Service;
import java.util.List;
import java.util.Map;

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
@RestController(value = "Gr1806Controller")
@RequestMapping(value = {"/gr/gr1806"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1806Controller extends BaseController {

    @Autowired
    GR1806Service service;

    @RequestMapping("/save-import")
    public AppResponse saveSlReturn(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/save-post-voucher")
    public AppResponse savePostVoucher(@RequestBody GrImport data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePostVoucher(data));
    }

    @RequestMapping("/remove-import")
    public AppResponse delete(
            @RequestParam("IMPORT_NO") Long importNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(importNo));
    }

    @RequestMapping("/save-pi-discount")
    public AppResponse saveDiscount(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveDiscount(dataList));
    }
    
       @RequestMapping("/save-import-addi-col-head")
    public AppResponse saveImportaddicolhead(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveImportaddicolhead(dataList));
    }
     @RequestMapping("/save-import-addi-col")
    public AppResponse saveImportaddicol(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveImportaddicol(dataList));
    }
}
