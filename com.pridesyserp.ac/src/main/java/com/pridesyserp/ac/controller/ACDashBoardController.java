/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.ACDashBoardDao;
import com.pridesyserp.ac.model.DashBoard;
import com.pridesyserp.ac.service.AcCommonService;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author LENOVO
 */
@RestController(value = "AcDashBoardController")
@RequestMapping(value = {"/ac/dashboard"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class ACDashBoardController extends BaseController {
    
    private ACDashBoardDao dashBoardDao;
    private AuthService authService;
    private AcCommonService service;
 

    @Autowired
    public ACDashBoardController(ACDashBoardDao _dashBoardDao, AcCommonService _service, AuthService _authService) {
        this.dashBoardDao = _dashBoardDao;
        this.service = _service;
        this.authService = _authService;
    }

//    @RequestMapping(vouchers)
//    public AppResponse getVouchers(@RequestParam Map<String, Object> params) {
//        return AppResponse.build(HttpStatus.OK).body(acCommonDao.getVouchers(params));
//    }

   
    @RequestMapping("/proc-get-voucher-detail")
    public AppResponse getTotalDrCrVoucher(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.getTotalDrCrVoucher(data));
    }
    
     @RequestMapping("/proc-approval-status")
    public AppResponse procApprovalStatus(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procApprovalStatus(data));
    }


  @RequestMapping("/proc-accounts-receivable")
    public AppResponse procAccountsReceivable(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procAccountsReceivable(data));
    }
    
     @RequestMapping("/proc-accounts-payble")
    public AppResponse procAccountsPayable(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procAccountsPayable(data));
    }
    
      @RequestMapping("/proc-cash-received")
    public AppResponse procCashReceived(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procCashReceived(data));
    }
   
    
    
      @RequestMapping("/proc-cash-payment")
    public AppResponse procCashPayment(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procCashPayment(data));
    }
   
     @RequestMapping("/proc-emp-attendence")
    public AppResponse procEmpAttendenceHistory(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procEmpAttendenceHistory(data));
    }
    
      @RequestMapping("/proc-emp-leave")
    public AppResponse procEmpLEaveHistory(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procEmpLEaveHistory(data));
    }
    
       @RequestMapping("/proc-emp-notice")
    public AppResponse procEmpNoticeHistory(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procEmpNoticeHistory(data));
    }
    
      @RequestMapping("/proc-trade-receivable-payble")
    public AppResponse procTradeReceivablePayble(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procTradeReceivablePayble(data));
    }
    
     @RequestMapping("/proc-trade-payble-paid")
    public AppResponse procTradePayblePaid(@RequestBody DashBoard data) {
        return AppResponse.build(HttpStatus.OK).body(dashBoardDao.procTradePayblePaid(data));
    }
    
     
   
  
}
