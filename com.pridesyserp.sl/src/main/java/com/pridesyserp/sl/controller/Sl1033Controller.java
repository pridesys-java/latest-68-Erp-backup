/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlSalescontract;
import com.pridesyserp.sl.service.SL1033Service;
import java.util.List;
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
@RestController(value = "Sl1033Controller")
@RequestMapping(value = {"/sl/sl1033"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Sl1033Controller extends BaseController {

    @Autowired
    SL1033Service service;

    @RequestMapping("/save-sales-contract")
    public AppResponse saveSalesContract(@RequestBody SlSalescontract data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveSalesContract(data));
    }

    @RequestMapping("/remove-sales-contract")
    public AppResponse delete(@RequestParam("CONTRACT_NO") Long contractNo) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(contractNo));
    }
    
    
    @RequestMapping("/save-doc-type")
    public AppResponse saveorderTypeHead(@RequestBody List<SlDoctype> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.savedocType(dataList));
    }
   

   
}
