package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.service.AC1001Service;
import com.pridesyserp.ac.dao.AC1001Dao;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1001Controller")
@RequestMapping(value = {"/ac/ac1001"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1001Controller extends BaseController {

    public static final String CHART_ADD = "/save-chart";

    public static final String CHART_REMOVE = "/remove-chart";

    public static final String APPLY_ALL = "/save-apply-all";

//remove-chart
    private AC1001Dao dao;
    private AC1001Service service;
    private AuthService authService;

    @Autowired
    public AC1001Controller(AC1001Dao _dao, AC1001Service _service, AuthService authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = authService;

    }

    @RequestMapping(CHART_ADD)
    public AppResponse saveChart(@RequestBody Chart chart) {
        return AppResponse.build(HttpStatus.OK).body(service.saveChart(chart));
    }

    @RequestMapping(CHART_REMOVE)
    public AppResponse removeChart(
            @RequestParam(value = KEY.ACC_NO) String chartNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.chartDelete(chartNo));
    }

//    @RequestMapping(APPLY_ALL)
//    public AppResponse saveProvConv(@RequestBody List<ChartCompany> chartCompanyList) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveApplyAll(chartCompanyList));
//    }
    
    @RequestMapping(APPLY_ALL)
    public AppResponse processApplyAll(
            @RequestParam(value = KEY.ACC_NO) Long accNo
    ) {
        dao.processApplyAll(accNo, authService.getCompanyNo(), authService.getEmpNo());
        return AppResponse.build(HttpStatus.OK);
    }

}
