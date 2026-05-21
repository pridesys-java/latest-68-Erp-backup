package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.jpa.entity.AcLccosthead;
import com.pridesyserp.ac.jpa.entity.InPurcontractLoan;
import com.pridesyserp.ac.service.AC1123Service;
import com.pridesyserp.ac.service.AC1303Service;
import com.pridesyserp.core.model.AppResponse;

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
 * @author Md. Meher Dewan
 */

@RestController(value = "AC1123Controller")
@RequestMapping(value = {"/ac/ac1123"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE,
        MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1123Controller {

    @Autowired
    AC1123Service service;

    @RequestMapping("/save-in-purcontract-loan")
    public AppResponse saveAppset(@RequestBody Map<String, Object> listData) {
        return AppResponse.build(HttpStatus.OK).body(service.saveInPurcontractLoan(listData));
    }

}
