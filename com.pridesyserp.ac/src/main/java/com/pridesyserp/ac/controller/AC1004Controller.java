package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1004Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.ac.service.AC1004Service;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1004Controller")
@RequestMapping(value = {"/ac/ac1004"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1004Controller extends BaseController {

    public static final String SAVE_VOUCHER = "/save-voucher";

    public static final String POST_VOUCHER_CLEARING = "/post-voucher-clearing";
    public static final String REMOVE_VOUCHER = "/remove-voucher";

    private AC1004Dao dao;
    private AC1004Service service;
    private AuthService authService;

    @Autowired
    public AC1004Controller(AC1004Dao _ac1004Dao, AC1004Service _service, AuthService _authService) {
        this.dao = _ac1004Dao;
        this.service = _service;
        this.authService = _authService;
    }

    @RequestMapping(SAVE_VOUCHER)
    public AppResponse saveVoucher(@RequestBody Voucher voucher) {
        return AppResponse.build(HttpStatus.OK).body(service.saveVoucher(voucher));
    }

    @RequestMapping(POST_VOUCHER_CLEARING)
    public AppResponse postVoucherClearing(
            @RequestParam Map<String, Object> params
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.postVoucherClearing(authService.getCompanyNo(), authService.getUserNo(), authService.getEmpNo(), params));
    }

    @RequestMapping(REMOVE_VOUCHER)
    public AppResponse removeBank(
            @RequestParam(value = KEY.V_NO) String vNo  
             
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.voucherDelete(vNo));
    }
    
    @RequestMapping("/voucher-clearing")
    public AppResponse postVoucherClearing(@RequestBody VoucherDtl voucher) {
       return AppResponse.build(HttpStatus.OK).body(dao.clearing( voucher));
    }
    
//     @RequestMapping("/save-void-voucher")
//    public AppResponse saveVoidVoucher(@RequestBody VoucherDtl voucher) {
//        return AppResponse.build(HttpStatus.OK).body(dao.saveVoidVoucher(voucher));
//    }
//    
      @RequestMapping("/save-void-voucher")
    public AppResponse saveVoidVoucher(
            @RequestParam(value = KEY.V_NO) Long vNo
    ) {
        return AppResponse.build(HttpStatus.OK).body(dao.saveVoidVoucher(vNo));
    }

}
