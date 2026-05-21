/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.controller;

import com.pridesyserp.ba.dao.BMDao;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "BMController")
@RequestMapping(value = {"/ba/bm"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class BMController {

    private static final String BM_1064_line_status = "/BM_1064/line-status";
    private static final String BM_1065_line_status = "/BM_1065/looming-machine-status";
    private static final String BM_1066_machine_status = "/BM_1066/machine-status";
    private static final String BM_1066_machine_status_dtl = "/BM_1066/machine-status-dtl";

    private BMDao dao;

    @Autowired
    public BMController(BMDao _dao) {
        dao = _dao;
    }

    @RequestMapping(BM_1064_line_status)
    public AppResponse getTopCustomer() {
        return AppResponse.build(HttpStatus.OK).body(dao.getLineStatus());
    }

    @RequestMapping(BM_1065_line_status)
    public AppResponse getLoomingMachineStatus() {
        return AppResponse.build(HttpStatus.OK).body(dao.getLoomingMachineStatus());
    }

    @RequestMapping(BM_1066_machine_status)
    public AppResponse getMachineStatus() {
        return AppResponse.build(HttpStatus.OK).body(dao.getMachineStatus());
    }

    @RequestMapping(BM_1066_machine_status_dtl)
    public AppResponse getMachineStatusDetail(@RequestParam(value = KEY.MACHINE_NAME) String machineName) {
        return AppResponse.build(HttpStatus.OK).body(dao.getMachineStatusDtl(machineName));
    }
}
