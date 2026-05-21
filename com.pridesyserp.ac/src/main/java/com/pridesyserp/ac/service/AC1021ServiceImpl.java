/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1021Dao;
import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
public class AC1021ServiceImpl implements AC1021Service {

    private final AC1021Dao dao;
    private AuthService authService;

    @Autowired
    public AC1021ServiceImpl(AC1021Dao _dao, AuthService _authService) {
        this.dao = _dao;
        this.authService = _authService;
    }

    @Override
    @Transactional
    public List<Voucher> saveTransactionChecking(List<Voucher> voucherList) {
        return dao.saveTransactionChecking(voucherList, authService.getUserNo());
    }
    
 
    @Transactional
    public List<VoucherDtl> saveVoucherDtl(List<VoucherDtl> dataList) {
        List<VoucherDtl> resultdata = new ArrayList<>();
        for (VoucherDtl data : dataList) {
        
            data.SS_CREATOR = authService.getUserNo();
            data.SS_OG_NO = authService.getCompanyNo();
            data.SS_COMPANY_NO = authService.getCompanyNo();
            data.SS_MODIFIER = authService.getUserNo();
            VoucherDtl datasave = dao.saveVoucherDtl(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }
}
