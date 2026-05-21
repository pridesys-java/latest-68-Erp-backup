package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse; 
import com.pridesyserp.hr.dto.HR1215Dto;
import com.pridesyserp.hr.service.HR1215Service; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollDtl;
import com.pridesyserp.hr.jpa.entity.HrPensionPayroll;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;
//#IMPORT_SECTION#



@RestController
@RequestMapping(value = {"/hr/hr1215"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1215Controller extends BaseController{

    @Autowired
    HR1215Service service;



     @RequestMapping("/save-hrpensionpayroll")
    public AppResponse hrPensionPayroll(@RequestBody HrPensionPayroll data){
        return AppResponse.build(HttpStatus.OK).body(service.hrPensionPayroll(data));
    }
    
    @RequestMapping("/create-hrpensionpayroll")
    public AppResponse createPensionPayroll(@RequestBody List<HR1215Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.createPensionPayroll(data));
    }
    
//    @RequestMapping("/remove-hrpensionpayroll")
////    public AppResponse delete(@RequestParam("PENSION_PAYROLL_NO") Long pensionPayrollNO){
//    public AppResponse delete(@RequestBody HrPensionPayroll data){
//        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
//    }
//    @RequestMapping("/remove-hrpensionpayrolldtl")
//    public AppResponse delete(@RequestBody HrPensionPayrollDtl data){
//        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
//    }
    //#API_SECTION#
    
    //Modify for multiple employee  tabs process/ok button
    @RequestMapping("/modify-hrpensionpayrolldtl-multiple") 
    public AppResponse modifyPensionPayrollMultiple(@RequestBody List<HR1215Dto> data){
        return AppResponse.build(HttpStatus.OK).body(service.modifyPensionPayrollMultiple(data));
    }
    


} 
