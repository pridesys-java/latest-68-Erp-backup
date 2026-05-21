/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.service.SL1032Service;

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
@RestController(value = "Sl1032Controller")
@RequestMapping(value = {"/sl/sl1032"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1032Controller extends BaseController {

    @Autowired
    SL1032Service service;

    @RequestMapping("/save-sl-collection")
    public AppResponse saveSlCollection(@RequestBody Map<String, Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.saveSlCollection(data));
    }
}
