/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedDtl;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedMst;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedXlUpload;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrPension;
import com.pridesyserp.hr.service.HR1204Service;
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
 * @author Asif Ahmed on April 21, 2022
 */
@RestController(value = "hr1204Controller")
@RequestMapping(value = {"/hr/hr1204"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1204Controller extends BaseController {

    @Autowired
    HR1204Service service;

    @RequestMapping("/save-bill-allow-ded")
    public AppResponse save(@RequestBody HrBillAllowDedMst data) {
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }

    @RequestMapping("/remove-bill-allow-ded-mst")
    public AppResponse delete(@RequestBody HrBillAllowDedMst data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    @RequestMapping("/remove-bill-allow-ded-dtl")
    public AppResponse delete(@RequestBody HrBillAllowDedDtl data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }

    @RequestMapping("/upload-excell-data")
    public AppResponse uploadExcellData(@RequestBody List<HrBillAllowDedXlUpload> data) {
        return AppResponse.build(HttpStatus.OK).body(service.uploadExcellData(data));
    }
    
//    @RequestMapping("/delete-bill-allow-ded")
//    public AppResponse deletePayrollElement(
//            @RequestParam("TYPE") String TYPE, 
//            @RequestParam("ID") Long ID) {
//        return AppResponse.build(HttpStatus.OK).body(service.deleteAllowedBill(TYPE, ID));
//    }

}
