package com.pridesyserp.kn.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.service.KN1404Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.kn.jpa.entity.InItemcomposition;


@RestController
@RequestMapping(value = {"/kn/kn1404"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Kn1404Controller extends BaseController {

    @Autowired
    KN1404Service service;

    @RequestMapping("/in-itemcomposition-list")
    public AppResponse inItemcompositionList(@RequestBody List<InItemcomposition> data) {
        return AppResponse.build(HttpStatus.OK).body(service.inItemcompositionList(data));
    }

    @RequestMapping("/in-item-single")
    public AppResponse inItemSingle(@RequestBody InItem data) {
        return AppResponse.build(HttpStatus.OK).body(service.inItemSingle(data));
    }

    //#API_SECTION#


} 
