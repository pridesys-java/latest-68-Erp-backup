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
import com.pridesyserp.gr.service.GR1808Service;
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
@RestController(value = "Gr1808Controller")
@RequestMapping(value = {"/gr/gr1808"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1808Controller extends BaseController {

    @Autowired
    GR1808Service service;

    @RequestMapping("/get-shipment-clearing")
    public AppResponse getShipmentClearing(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getShipmentClearing(data));
    }

    @RequestMapping("/update")
    public AppResponse updateShipmentClearing(@RequestBody Map<String,Object> data) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.updateShipmentClearing(data));
    }

    @RequestMapping("/document/details/{IMPORT_NO}")
    public AppResponse shipmentDetails(@RequestParam Long importNo) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.shipmentDetails(importNo));
    }

    @RequestMapping("/logistic/remove/{TRANSPORT_ID}")
    public AppResponse removeLogistic(@RequestParam Long transportId) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.removeLogistic(transportId));
    }

    @RequestMapping("/comments/details/{REF_ID}")
    public AppResponse getCommentDetails(@RequestParam String refId) throws Exception {
        return AppResponse.build(HttpStatus.OK).body(service.getCommentDetails(refId));
    }
}
