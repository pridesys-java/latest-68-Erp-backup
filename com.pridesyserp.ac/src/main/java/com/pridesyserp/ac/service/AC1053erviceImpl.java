/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1053Dao;
import com.pridesyserp.ac.model.BudgetTransfer;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1053erviceImpl implements AC1053Service {

    private AuthService authService;
    private AC1053Dao dao;

    @Autowired
    public AC1053erviceImpl(AuthService _authService, AC1053Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    
    @Override
    @Transactional
    public List<BudgetTransfer> saveBudgetTransfer(List<BudgetTransfer> budgetTransfer) {
        for (BudgetTransfer bTrans : budgetTransfer) {
            bTrans.SS_CREATOR = authService.getUserNo();
            bTrans.SS_OG_NO = authService.getCompanyNo();
            bTrans.COMPANY_NO = authService.getCompanyNo();
            bTrans.SS_MODIFIER = authService.getUserNo();
            bTrans.SUBMIT_BY = authService.getUserNo();
            // dao.saveVoucherTypes(vType);

            BudgetTransfer bTransfer = dao.saveBudgetTransfer(bTrans);

            if (bTransfer.SQL_STATE != KEY.SQL_DELETE) {
                dao.saveBudgetTransfer(bTransfer);
            }

            

        }
        return budgetTransfer;
    }
}