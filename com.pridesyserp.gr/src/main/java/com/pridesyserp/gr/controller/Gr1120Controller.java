package com.pridesyserp.gr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.gr.service.GR1120Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.gr.jpa.entity.SlCustomer;
import com.pridesyserp.gr.jpa.entity.GrBuyersize;
import com.pridesyserp.gr.jpa.entity.GrBuyersubdept;
import com.pridesyserp.gr.jpa.entity.GrBuyersubdeptsize;
import com.pridesyserp.gr.jpa.entity.GrBuyercuttoff;
import com.pridesyserp.gr.jpa.entity.GrColorgroup;
import com.pridesyserp.gr.jpa.entity.GrBuyerdoc;
import com.pridesyserp.gr.jpa.entity.GrBuyerterms;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/gr/gr1120"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Gr1120Controller extends BaseController {

    @Autowired
    GR1120Service service;

    @RequestMapping("/sl-customer-single")
    public AppResponse slCustomerSingle(@RequestBody SlCustomer data) {
        return AppResponse.build(HttpStatus.OK).body(service.slCustomerSingle(data));
    }

    @RequestMapping("/gr-buyersize-list")
    public AppResponse grBuyersizeList(@RequestBody List<GrBuyersize> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyersizeList(data));
    }

    @RequestMapping("/gr-buyersubdept-list")
    public AppResponse grBuyersubdeptList(@RequestBody List<GrBuyersubdept> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyersubdeptList(data));
    }

    @RequestMapping("/gr-buyersubdeptsize-list")
    public AppResponse grBuyersubdeptsizeList(@RequestBody List<GrBuyersubdeptsize> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyersubdeptsizeList(data));
    }

    @RequestMapping("/gr-buyercuttoff-list")
    public AppResponse grBuyercuttoffList(@RequestBody List<GrBuyercuttoff> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyercuttoffList(data));
    }

    @RequestMapping("/gr-colorgroup-list")
    public AppResponse grColorgroupList(@RequestBody List<GrColorgroup> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grColorgroupList(data));
    }

    @RequestMapping("/gr-buyerdoc-list")
    public AppResponse grBuyerdocList(@RequestBody List<GrBuyerdoc> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyerdocList(data));
    }

    @RequestMapping("/gr-buyerterms-list")
    public AppResponse grBuyertermsList(@RequestBody List<GrBuyerterms> data) {
        return AppResponse.build(HttpStatus.OK).body(service.grBuyertermsList(data));
    }

    //#API_SECTION#
}
