package com.pridesyserp.in.controller;

import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.in.jpa.entity.InReq;
import com.pridesyserp.in.jpa.entity.InReqapproval;
import com.pridesyserp.in.service.IN1299Service;
import java.util.HashMap;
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
@RestController(value = "In1299Controller")
@RequestMapping(value = {"/in/in1299"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class In1299Controller extends BaseController {

    @Autowired
    IN1299Service service;

    @RequestMapping("/save-requisition")
    public AppResponse saveReq(@RequestBody Map<String, Object> data) {
        
        long sqlState = Long.parseLong(data.get("SQL_STATE").toString() );

        Map<String, Object> res = service.saveReq(data);

        if (sqlState == 1) { // insert
            Map<String, Object> params = new HashMap<>();

            params.put("REQ_NO", res.get("REQ_NO"));
            params.put("REQ_FROM", res.get("REQ_FROM"));

            service.procPostInsert(params);
        }
        return AppResponse.build(HttpStatus.OK).body(res);
    }

    @RequestMapping("/proc-main-submit")
    public AppResponse procMainSubmit(@RequestBody Map<String, Object> data) {
        return AppResponse.build(HttpStatus.OK).body(service.procMainSubmit(data));
    }

    @RequestMapping("/save-approval-path")
    public AppResponse saveMasterList(@RequestBody List<InReqapproval> dataList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveApprovalList(dataList));
    }

}
