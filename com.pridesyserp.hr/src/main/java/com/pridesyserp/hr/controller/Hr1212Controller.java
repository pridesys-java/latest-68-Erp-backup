package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1212Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategory;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategoryEle;

@RestController
@RequestMapping(value = {"/hr/hr1212"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1212Controller extends BaseController {

    @Autowired
    HR1212Service service;

    @RequestMapping("/save-hrpenpayrollcategory")
    public AppResponse hrPenPayrollCategory(@RequestBody HrPenPayrollCategory data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrPenPayrollCategory(data));
    }

    @RequestMapping("/remove-hrpenpayrollcategory")
    public AppResponse delete(@RequestBody HrPenPayrollCategory data){
        return AppResponse.build(HttpStatus.OK).body(service.delete(data));
    }
    @RequestMapping("/remove-hrpenpayrollcategoryele")
    public AppResponse delete(@RequestBody HrPenPayrollCategoryEle data){
        return AppResponse.build(HttpStatus.OK).body(service.delete2(data));
    }
    //#API_SECTION#
}
