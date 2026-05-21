/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.ACCommonDao;
import com.pridesyserp.ac.model.SystemErr;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.ac.service.AcCommonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author pridesys
 */
@RestController(value = "AcCommonController")
@RequestMapping(value = {"/ac/common"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class ACCommonController extends BaseController {

    public static final String SAVE_ERROR_LOG = "/save-error-log";
    public static final String vouchers = "/get-vouchers";
    public static final String NATURE_NO1 = "/get-nature-no1";
    public static final String COUNT_PAY_TO_ACCOUNT = "/get-count-pay-to-account";
    public static final String COS_CENTER_FOR_ALL = "/get-cos-center-for-all";

    //get-post-trn-no
    private ACCommonDao acCommonDao;
    private AuthService authService;
    private AcCommonService service;
 

    @Autowired
    public ACCommonController(ACCommonDao _acCommonDao, AcCommonService _service, AuthService _authService) {
        this.acCommonDao = _acCommonDao;
        this.service = _service;
        this.authService = _authService;
    }

//    @RequestMapping(vouchers)
//    public AppResponse getVouchers(@RequestParam Map<String, Object> params) {
//        return AppResponse.build(HttpStatus.OK).body(acCommonDao.getVouchers(params));
//    }

    @RequestMapping(NATURE_NO1)
    public AppResponse getNatures1(
            @RequestParam(value = KEY.NATURE_NO) Long chekNo) {
        return AppResponse.build(HttpStatus.OK).body(acCommonDao.getNatures1(chekNo));
    }

    @RequestMapping(COUNT_PAY_TO_ACCOUNT)
    public AppResponse getCountPayToAccount(
            @RequestParam(value = KEY.CHEQUE_NO) Long chekNo) {
        return AppResponse.build(HttpStatus.OK).body(acCommonDao.getCountPayToAccount(chekNo));
    }

    @RequestMapping(COS_CENTER_FOR_ALL)
    public AppResponse getCosCenterForAll(
            @RequestParam(value = KEY.STARAT_NO) Long stNo,
            @RequestParam(value = KEY.LIMIT_NO) Long ltNo
    ) {
        //return AppResponse.build(HttpStatus.OK).body(service.getCosCenterForAll(stNo, ltNo));
        return AppResponse.build(HttpStatus.OK).body(service.getCosCenterForAll(stNo, ltNo));
    }

    @RequestMapping(SAVE_ERROR_LOG)
    public AppResponse saveErrorLog(@RequestBody SystemErr errorLog) {
        return AppResponse.build(HttpStatus.OK).body(service.saveErrorLog(errorLog));
    }
   
    @RequestMapping("/save-user-theme")
    public AppResponse updateSaconfig(
            @RequestParam(required = false, value = "THEME") String theme
    ) {
        return AppResponse.build(HttpStatus.OK).body(acCommonDao.userTheme(theme));
    }

    @RequestMapping("/save-user-page-size")
    public AppResponse userPageSizeg(
            @RequestParam(required = false, value = "PAGE_SIZE") String defaultPageSize
    ) {
        return AppResponse.build(HttpStatus.OK).body(acCommonDao.userPageSizeg(defaultPageSize));
    }
    
    
    @RequestMapping("/save-session")
    public AppResponse saveSession(
            @RequestParam(required = false, value = "OS_USER_NAME") String userNmae,
            @RequestParam(required = false, value = "OS_NAME") String osName,
            @RequestParam(required = false, value = "OS_TIMEZONE") String ostimeZone,
            @RequestParam(required = false, value = "OS_REGION") String osRegion,
            @RequestParam(required = false, value = "IP_ADDR_OWN") String ipAddrsOwn,
            @RequestParam(required = false, value = "IP_ADDR_CURR") String ipAddrCurr,
            @RequestParam(required = false, value = "LOGON_PC_NAME") String logonPcName,
            @RequestParam(required = false, value = "APP_OS_NAME") String appOsName,
            @RequestParam(required = false, value = "DEVICE_NO") Long deviceNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(acCommonDao.saveSession(userNmae,osName,ostimeZone,osRegion
        ,ipAddrsOwn,ipAddrCurr,logonPcName,appOsName,deviceNo));
    }
}
