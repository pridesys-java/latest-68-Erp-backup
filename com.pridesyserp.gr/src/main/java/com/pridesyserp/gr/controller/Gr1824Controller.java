/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
import com.pridesyserp.gr.service.GR1824Service;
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
@RestController(value = "Gr1824Controller")
@RequestMapping(value = {"/gr/gr1824"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1824Controller extends BaseController {

    @Autowired
    GR1824Service service;

  
    @RequestMapping("/save-invoice-register")
    public AppResponse saveSetup(@RequestBody List<GrInvoice> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveCommercialInvoiceRegister(dataList));
    }
    
  
    @RequestMapping("/proc-approve")
    public AppResponse procApprove(@RequestBody List<GrInvoice> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.procApprove(dataList));
    }
}