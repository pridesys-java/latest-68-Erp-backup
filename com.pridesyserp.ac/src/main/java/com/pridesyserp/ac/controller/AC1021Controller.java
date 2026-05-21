package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1021Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.ac.service.AC1021Service;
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

@RestController(value = "AC1021Controller")
@RequestMapping(value = {"/ac/ac1021"}, method = RequestMethod.POST, consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
public class AC1021Controller extends BaseController {

    public static final String VOUCHERS = "/get-vouchers";

    public static final String TRANSACTION_CHECKING_ADD = "/save-transaction-checking";

    private final AC1021Dao dao;
    private final AC1021Service service;
    private final AuthService authService;

    @Autowired
    public AC1021Controller(AC1021Dao _dao, AC1021Service _service, AuthService _authService) {
        this.dao = _dao;
        this.service = _service;
        this.authService = _authService;
    }

//    @RequestMapping(VOUCHERS)
//    public AppResponse getVouchers(@RequestParam Map<String, Object> params) {
//        return AppResponse.build(HttpStatus.OK).body(dao.getVouchers(params));
//    }

    @RequestMapping(TRANSACTION_CHECKING_ADD)
    public AppResponse saveTransactionChecking(@RequestBody List<Voucher> voucherList) {
        return AppResponse.build(HttpStatus.OK).body(service.saveTransactionChecking(voucherList));
    }
    
      @RequestMapping("/save-voucher-dtl")
    public AppResponse saveVoucherDtl(@RequestBody List<VoucherDtl> voucherList
    ) {
        return AppResponse.build(HttpStatus.OK).body(service.saveVoucherDtl(voucherList));
    }
}
