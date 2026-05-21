/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.dto.SL1004Dto;
import com.pridesyserp.sl.jpa.entity.SlReturn;
import com.pridesyserp.sl.service.SL1004Service;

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
@RestController(value = "Sl1004Controller")
@RequestMapping(value = {"/sl/sl1004"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1004Controller extends BaseController {

    @Autowired
    SL1004Service service;

    @RequestMapping("/save-sl-return")
    public AppResponse saveSlReturn(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlReturn(data));
    }

    @RequestMapping("/save-post")
    public AppResponse savePost(@RequestBody SlReturn data) {
        return AppResponse.build(HttpStatus.OK).body(service.savePost(data));

    }

    @RequestMapping("/remove-sl-return")
    public AppResponse delete(@RequestBody SlReturn data) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
      @RequestMapping("/proc-after-save")
    public AppResponse procAfterSave(@RequestBody SlReturn data) {
        return AppResponse.build(HttpStatus.OK).body(service.procAfterSave(data));

    }
    
//     @RequestMapping("/save-sl-return1")
//    public AppResponse saveSlReturn1(@RequestBody SL1004Dto data) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveSlInvoice(data));
//    }
    
}
