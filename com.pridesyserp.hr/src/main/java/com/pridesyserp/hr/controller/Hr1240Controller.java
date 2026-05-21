package com.pridesyserp.hr.controller;


import com.pridesyserp.core.model.AppResponse; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.MediaType; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestMethod; 
import org.springframework.web.bind.annotation.RestController; 
import com.pridesyserp.hr.jpa.entity.HrPrlApproval;
import com.pridesyserp.hr.service.HR1240Service;
//#IMPORT_SECTION#


@RestController
@RequestMapping(value = {"/hr/hr1240"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1240Controller extends BaseController{

    @Autowired
    HR1240Service service;

    @RequestMapping("/save-approval-path")
    public AppResponse saveApprovalPath(@RequestBody List<HrPrlApproval> data){
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalPath(data));
    }
    //#API_SECTION#

} 
