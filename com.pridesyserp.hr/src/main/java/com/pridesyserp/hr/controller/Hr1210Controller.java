
package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturn;
import com.pridesyserp.hr.jpa.entity.HrEmpTaxreturnExternal;
import com.pridesyserp.hr.service.HR1210Service;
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
 * @author rajuan
 */
@RestController(value = "Hr1210Controller")
@RequestMapping(value = {"/hr/hr1210"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1210Controller extends BaseController{
    
    @Autowired
    HR1210Service service;

    @RequestMapping("/save-tax-return-list")
    public AppResponse saveTaxReturnList(@RequestBody List<HrEmpTaxreturn> dataList) {
        
        List<HrEmpTaxreturn> data = service.saveTaxReturnList(dataList);
        service.updatePostInsert(dataList);
        
        return AppResponse.build(HttpStatus.OK).body(data);
    }

    @RequestMapping("/save-tax-return-list-external")
    public AppResponse saveTaxReturnExternalList(@RequestBody List<HrEmpTaxreturnExternal> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTaxReturnExternalList(dataList));
    }
    
}
