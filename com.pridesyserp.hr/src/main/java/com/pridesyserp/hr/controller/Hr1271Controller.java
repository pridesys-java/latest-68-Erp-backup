package com.pridesyserp.hr.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.hr.service.HR1271Service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.pridesyserp.hr.jpa.entity.HrDiscipClaimOrder;
//#IMPORT_SECTION#

@RestController
@RequestMapping(value = {"/hr/hr1271"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class Hr1271Controller extends BaseController {

    @Autowired
    HR1271Service service;

    @RequestMapping("/hr-discip-claim-order")
    public AppResponse hrDiscipClaimOrder(@RequestBody HrDiscipClaimOrder data) {
        return AppResponse.build(HttpStatus.OK).body(service.hrDiscipClaimOrder(data));
    }

    //#API_SECTION#
}
