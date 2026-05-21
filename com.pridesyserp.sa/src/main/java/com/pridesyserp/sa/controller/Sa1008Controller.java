/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sa.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sa.dto.Sa1008Dto;
import com.pridesyserp.sa.jpa.entity.SaCompRepfooter;
import com.pridesyserp.sa.jpa.entity.SaUserLoginpriv;
import com.pridesyserp.sa.service.SA1008Service;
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
@RestController(value = "SA1008Controller")
@RequestMapping(value = {"/sa/sa1008"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sa1008Controller extends BaseController {

    @Autowired
    SA1008Service service;

//    @RequestMapping("/save-role")
//    public AppResponse save(@RequestBody SaRole data) {
//        return AppResponse.build(HttpStatus.OK).body(service.save(data));
//    }

    @RequestMapping("/save-user-privilege")
    public AppResponse userPrivilege(@RequestBody List<Sa1008Dto> data) {
        return AppResponse.build(HttpStatus.OK).body(service.userPrivilege(data));
    }

    @RequestMapping("/save-grant-privilege")
    public AppResponse grantPrivilege(@RequestBody List<Sa1008Dto> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grantPrivilege(data));
    }
    

    @RequestMapping("/change-password")
    public AppResponse changePassword(@RequestBody List<Sa1008Dto> data) {
        return AppResponse.build(HttpStatus.OK).body(service.changePassword(data));
    }
    
    @RequestMapping("/save-login-privilege")
    public AppResponse loginPrivilege(@RequestBody List<SaUserLoginpriv> data) {
        return AppResponse.build(HttpStatus.OK).body(service.loginPrivilege(data));
    }
    

}
