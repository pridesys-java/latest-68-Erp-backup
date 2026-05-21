package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InBrand;
import com.pridesyserp.in.service.IN1298Service;
import java.util.List;
import java.util.Map;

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
@RestController(value = "In1298Controller")
@RequestMapping(value = {"/in/in1298"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1298Controller extends BaseController {

    @Autowired
    IN1298Service service;

    @RequestMapping("/save-brand-setup-list")
    public AppResponse saveBrand(@RequestBody List<Map<String, Object>> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveBrandList(dataList));
    }

}
