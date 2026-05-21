/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.dto.HR1325Dto;
import com.pridesyserp.hr.dto.Hr_1325_Dto_parent;
import com.pridesyserp.hr.jpa.entity.HrFuelBill;
import com.pridesyserp.hr.jpa.entity.HrFuelBillMst;
import com.pridesyserp.hr.service.HR1325Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/hr/hr1325"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1325Controller extends BaseController{
    
    @Autowired
    HR1325Service service;



    @RequestMapping("/save-hrfuelbillmst")
    public AppResponse hrPensionPayroll(@RequestBody HrFuelBillMst data){
        return AppResponse.build(HttpStatus.OK).body(service.save(data));
    }
    
    @RequestMapping("/create-fuelbillmst")
    public AppResponse createPensionPayroll(@RequestBody List<HR1325Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.createFuelBillMst(data));
    }
    
    @RequestMapping("/delete-fuelbillmst")
    public AppResponse deleteFuelBillMst(@RequestBody List<HR1325Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.deleteFuelBillMst(data));
    }
    
    @RequestMapping("/remove-hrfuelbillmst")
    public AppResponse delete(@RequestBody HrFuelBillMst data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    
    @RequestMapping("/remove-hrfuelbill")
    public AppResponse delete(@RequestBody List<HrFuelBill> data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    
    @RequestMapping("/process-excell-data")
    public AppResponse getExcelSheetData(@RequestBody Hr_1325_Dto_parent data){
        return AppResponse.build(HttpStatus.OK).body(service.getExcelSheetData(data));
    }
    
}
