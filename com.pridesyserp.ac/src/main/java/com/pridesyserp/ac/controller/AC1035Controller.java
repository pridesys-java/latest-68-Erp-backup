/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1035Dao;

import com.pridesyserp.ac.service.AC1035Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AC1035Controller")
@RequestMapping(value = {"/ac/ac1035"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1035Controller extends BaseController {

   
    public static final String SEARCH_VIEW = "/search-view";
  

    private AC1035Dao dao;
    private AC1035Service service;
    private AuthService authService;

    @Autowired
    public AC1035Controller(AC1035Dao dao, AC1035Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

   

    @RequestMapping(SEARCH_VIEW)
    public AppResponse searchView(
           // @RequestHeader(value = KEY.TOKEN) String token,
            @RequestParam(value = KEY.TOKEN) String token,
            @RequestParam(value = KEY.POST_FLG) String postFlag,
            @RequestParam(value = KEY.START_DATE) Date startDate,
            @RequestParam(value = KEY.END_DATE) Date endDate,
            @RequestParam(value = KEY.BA_NO) Long baNo,
            @RequestParam(value = KEY.COST_NO) Long costNo,
            @RequestParam(value = KEY.ACC_NO) Long accNo) {
        dao.searchView(token, postFlag, startDate, endDate, baNo, costNo, accNo, authService.getCompanyNo());
        return AppResponse.build(HttpStatus.OK);
        //p_token_no
    }

   
}
