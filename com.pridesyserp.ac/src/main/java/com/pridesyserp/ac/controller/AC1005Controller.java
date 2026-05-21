package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.model.Period;
import com.pridesyserp.ac.dao.AC1005Dao;
import com.pridesyserp.ac.model.GroupPeriod;
import com.pridesyserp.ac.service.AC1005Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1005Controller")
@RequestMapping(value = {"/ac/ac1005"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1005Controller extends BaseController {

    public static final String SAVE_PERIOD = "/save-period";
    public static final String SAVE_GROUP_PERIOD = "/save-group-period";
  
    public static final String SAVE_OPENING_PERIODS = "/save-opening-periods";
    public static final String REMOVE_PERIOD = "/remove-period";
    public static final String PERIOD_CLOSE = "/period-close";
    public static final String PROCESS_PERIOD = "/process-period";
    public static final String PERIOD_CLOSE_DATA = "/get-period-close";

    private AC1005Dao dao;
    private AC1005Service service;
    private AuthService authService;

    @Autowired
    public AC1005Controller(AC1005Dao dao, AC1005Service service, AuthService authService) {
        this.dao = dao;
        this.service = service;
        this.authService = authService;
    }

    @RequestMapping(SAVE_PERIOD)
    public AppResponse savePeriod(@RequestBody Period period) {
        return AppResponse.build(HttpStatus.OK).body(service.savePeriod(period));
    }

    @RequestMapping(SAVE_GROUP_PERIOD)
    public AppResponse savePeriod(@RequestBody GroupPeriod period) {
        return AppResponse.build(HttpStatus.OK).body(service.saveGroupPeriod(period));
    }

  

    @RequestMapping(SAVE_OPENING_PERIODS)
    public AppResponse saveOpeningPeriods(
            @RequestBody Map<String, Object> params
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.saveOpeningPeriods(params, authService.getUserNo(), authService.getCompanyNo()));
    }

    @RequestMapping(REMOVE_PERIOD)
    public AppResponse removePeriod(
            @RequestParam(value = KEY.GROUPPERIOD_NO) String periodNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.removePeriod(periodNo));
    }

    @RequestMapping(PERIOD_CLOSE)
    public AppResponse periodClose(
            @RequestParam(value = KEY.PERIOD_NO) String periodNo,
            @RequestParam(value = KEY.P_MAX_PRO) Long maxPro) {
        dao.periodClose(periodNo, maxPro);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(PROCESS_PERIOD)
    public AppResponse processPeriod(
            @RequestParam(value = KEY.PERIOD_NO) Long periodNo,
            @RequestParam(value = KEY.START_DATE) Date startDate,
            @RequestParam(value = KEY.END_DATE) Date endDate,
            //  @RequestParam(value = KEY.OPENPERIOD_NO) Long OPENPERIOD_NO,
            @RequestParam(value = KEY.OPENPERIOD_NO) Long openPeriodNo,
            @RequestParam(value = KEY.P_MAX_PERIOD_NO) Long maxPeriodNo) {
        dao.processPeriod(periodNo, startDate, endDate, authService.getEmpNo(), authService.getCompanyNo(), openPeriodNo, maxPeriodNo);
        return AppResponse.build(HttpStatus.OK);
    }

    @RequestMapping(PERIOD_CLOSE_DATA)
    public AppResponse getPeriodClose(@RequestParam(value = KEY.PERIOD_NO) Long periodNo) {
        return AppResponse.build(HttpStatus.OK).body(dao.getPeriodClose(periodNo));
    }

}
