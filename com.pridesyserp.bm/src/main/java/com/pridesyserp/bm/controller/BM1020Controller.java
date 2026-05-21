
package com.pridesyserp.bm.controller;

import com.pridesyserp.bm.jpa.entity.BmCurrencyRate;
import com.pridesyserp.bm.service.BM1020Service;
import com.pridesyserp.core.model.AppResponse;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "BM1020Controller")
@RequestMapping(value = {"/bm/bm1020"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class BM1020Controller extends BaseController {
    
    @Autowired
    BM1020Service service;

    @RequestMapping("/save-bmcurrencyrate")
    public AppResponse save(@RequestBody List<BmCurrencyRate> data) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBmCurrencyRate(data));
    }
    @RequestMapping("/remove-bmcurrencyrate")
    public AppResponse delete(@RequestBody Long id) {
        return AppResponse.build(HttpStatus.OK).body(service.delete(id));
    }
    
}
