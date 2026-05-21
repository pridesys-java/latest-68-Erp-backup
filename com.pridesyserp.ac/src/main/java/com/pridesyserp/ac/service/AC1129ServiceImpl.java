/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1129Dao;
import com.pridesyserp.ac.model.TrnDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1129ServiceImpl implements AC1129Service {
    
   private AuthService authService;
    private AC1129Dao dao;

    @Autowired
    public AC1129ServiceImpl(AuthService _authService, AC1129Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Override
    @Transactional
    public List<TrnDtl> saveTrnDtl(List<TrnDtl> trnDtls) {      
        
        for (TrnDtl trnDtl : trnDtls) {
            trnDtl.SS_CREATOR = authService.getUserNo();
            trnDtl.SS_OG_NO = authService.getCompanyNo();
            trnDtl.COMPANY_NO = authService.getCompanyNo();
            trnDtl.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            // dao.saveTrnDtl(trnDtl);
            TrnDtl trnDetails = dao.saveTrnDtl(trnDtl);

        }
        return trnDtls;
    }
}
