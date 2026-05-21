/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1022Dao;

import com.pridesyserp.ac.model.CheckSetup;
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
public class AC1022ServiceImpl implements AC1022Service {
 private AuthService authService;
    private AC1022Dao dao;

    @Autowired
    public AC1022ServiceImpl(AuthService _authService, AC1022Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }
    @Override
    @Transactional
    public List<CheckSetup> saveCheckSetups(List<CheckSetup> checkSetups) {
        List<CheckSetup> resultCheckSetup = new ArrayList<>();
        for (CheckSetup vType : checkSetups) {
            
            if (vType.SQL_STATE == 1) {
         
            if (vType.AUTO_CHECKBOOK_ID >0) {
              dao.generateChkBookId(vType);
            }
        

        }
            
            vType.SS_CREATOR = authService.getUserNo();
            vType.SS_OG_NO = authService.getCompanyNo();
            vType.COMPANY_NO = authService.getCompanyNo();
            vType.SS_MODIFIER = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            CheckSetup vtypes = dao.saveCheckSetups(vType);

            if (vtypes.SQL_STATE != KEY.SQL_DELETE) {

                resultCheckSetup.add(vtypes);
            }

        }
        return resultCheckSetup;
    }
    
    
    
}