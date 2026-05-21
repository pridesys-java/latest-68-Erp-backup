/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.rnd.controller;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.rnd.jpa.model.JubaTestItem;
import com.pridesyserp.rnd.service.RndCommonService;
import java.util.HashMap;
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
 * @author pridesys
 */
@RestController(value = "rndsssCommonController")
@RequestMapping(value = {"/in/in1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class CommonController {
    @Autowired RndCommonService service;
    @Autowired AuthService authService;
    @Autowired KeyDao keyDao;
    
    @RequestMapping("/save")
    public AppResponse save( @RequestBody JubaTestItem data) {
      return AppResponse.build(HttpStatus.OK).body(service.saveItems(data));
    }
    
    @RequestMapping("/delete")
    public AppResponse delete( @RequestBody JubaTestItem data) {
      return AppResponse.build(HttpStatus.OK).body(service.deleteItem(data));
    }
    
    @RequestMapping("/controller_path")
    public AppResponse delete( ) {
        Map<String ,Object> params=new HashMap<>();
        params.put("P_PREFIX_CHAR","PRI");
        return AppResponse.build(HttpStatus.OK).body(keyDao.getId("HR_REQ","REQ_ID", 5678L));
    }
    
}
