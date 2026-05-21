package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1010Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.ac.service.AC1010Service;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.AppResponse;

import com.pridesyserp.core.service.AuthService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1010Controller")
@RequestMapping(value = {"/ac/ac1010"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1010Controller extends BaseController {

    public static final String VOUCHERS = "/get-vouchers";
    public static final String VOUCHERS_DTLS = "/get-vouchers-dtls";
    public static final String DEFAULT_DUTIES = "/get-default-duties";
    public static final String UNPOSTED_TRANSACTION_ADD = "/save-unposted-transaction";
    public static final String VOUCHER_PREPARED_BY = "/get-voucher-prepared-by";

    private final AC1010Dao dao;
    private final AC1010Service service;
    private final AuthService authService;

    @Autowired
    public AC1010Controller(AC1010Dao _dao, AC1010Service _service, AuthService _authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = _authService;
    }

    

    @RequestMapping(UNPOSTED_TRANSACTION_ADD)
    public AppResponse saveUnpostedTransaction(@RequestBody List<Voucher> voucherList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveUnpostedTransaction(voucherList, "1", 1L));
    }
    
      @RequestMapping("/save-voucher-dtl")
    public AppResponse saveVoucherDtl(@RequestBody List<VoucherDtl> voucherList 
          
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.saveVoucherDtl(voucherList));
    }

    
}
