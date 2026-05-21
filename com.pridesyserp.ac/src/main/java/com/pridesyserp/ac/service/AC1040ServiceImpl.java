/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1040Dao;
import com.pridesyserp.ac.model.RefCompany;
import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.ac.model.VoucherDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
public class AC1040ServiceImpl implements AC1040Service {

    private AuthService authService;
    private AC1040Dao dao;

    @Autowired
    public AC1040ServiceImpl(AuthService _authService, AC1040Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Transactional
    public Reference saveReference(Reference reference) {
        reference.SS_CREATOR = authService.getUserNo();
        reference.SS_OG_NO = authService.getCompanyNo();
        reference.SS_MODIFIER = authService.getUserNo();
        reference.COMPANY_NO = authService.getCompanyNo();
        //bank = dao.saveBank(bank);

        if (reference.SQL_STATE != KEY.SQL_DELETE) {
            reference = dao.saveReference(reference);
        }

        if (reference.RefCompanyList != null) {
            //   this.saveBankDtls(bank.bankDtls);
            reference.RefCompanyList = this.saveRefCompany(reference.RefCompanyList);
        }

        return reference;
    }

  //  @Transactional
    public List<RefCompany> saveRefCompany(List<RefCompany> RefCompanyList) {
        List<RefCompany> resultRefCompany = new ArrayList<>();
       //Reference reference = new Reference();
       
      //   for (VoucherDtl voucherDtl : voucher.voucherDtlList)
        for (RefCompany RefType : RefCompanyList) {
            RefType.SS_CREATOR = authService.getUserNo();
            RefType.SS_OG_NO = authService.getCompanyNo();
         //   RefType.COMPANY_NO = authService.getCompanyNo();
            RefType.SS_MODIFIER = authService.getUserNo();
            RefType.REF_NO = Reference.REF_NUMBER;
            
            RefCompany refdtl = dao.saveRefCompany(RefType);
            if (refdtl.SQL_STATE != KEY.SQL_DELETE) {
                resultRefCompany.add(refdtl);
            }

        }
        return resultRefCompany;
    }
    
    
    
    
   
}
