/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InItem;
import com.pridesyserp.in.service.IN1163Service;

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
 * IN_1163 Fixed Asset Item
 */
@RestController(value = "In1163Controller")
@RequestMapping(value = {"/in/in1163"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1163Controller extends BaseController {

    @Autowired
    IN1163Service service;

    @RequestMapping("/save-item")
    public AppResponse saveItem(@RequestBody Map<String, Object> data) {
        return service.saveItem(data);
    }
    
     @RequestMapping("/save-item-change")
    public AppResponse saveItemChange(@RequestBody Map<String, Object> data) {
        return service.saveItemChange(data);
    }
    
     @RequestMapping("/save-store-item")
    public AppResponse saveStoreItem(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveStoreItem(data));
    }
    
    
    @RequestMapping("/remove-item")
    public AppResponse delete(
            @RequestParam("ITEM_NO") Long itemNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(itemNo));
    }
    

}
