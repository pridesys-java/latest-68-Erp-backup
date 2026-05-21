/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1128Dao;
import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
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
public class AC1128ServiceImpl implements AC1128Service {

    private AuthService authService;
    private AC1128Dao dao;

    @Autowired
    public AC1128ServiceImpl(AuthService _authService, AC1128Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

   
    @Override
    @Transactional
    public Negotiation saveNegotiation(Negotiation nego) {
        nego.SS_CREATOR = authService.getUserNo();
        nego.SS_OG_NO = authService.getCompanyNo();
        nego.SS_MODIFIER = authService.getUserNo();
        nego.COMPANY_NO = authService.getCompanyNo();
       
        if (nego.SQL_STATE != KEY.SQL_DELETE) {

            nego = dao.saveNegotiation(nego);
        }


        if (nego.negoFundList != null) {
            nego.negoFundList = this.saveNegoFund(nego.negoFundList);
        }

        return nego;
    }
    
    @Override
    @Transactional
    public List<NegoDtl> saveNegoDtl(List<NegoDtl> NegosDtl) {
        List<NegoDtl> resultNegoDtl = new ArrayList<>();
        for (NegoDtl negoDtl : NegosDtl) {
            negoDtl.SS_CREATOR = authService.getUserNo();
            negoDtl.SS_OG_NO = authService.getCompanyNo();
            negoDtl.COMPANY_NO = authService.getCompanyNo();
            negoDtl.SS_MODIFIER = authService.getUserNo();
            negoDtl.NEGOTIATION_NO = Negotiation.NEGO_NO;

            NegoDtl ngDtl = dao.saveNegoDtl(negoDtl);
            if (ngDtl.SQL_STATE != KEY.SQL_DELETE) {

                resultNegoDtl.add(ngDtl);
            }
        }
        return resultNegoDtl;
    }

    @Override
    //@Transactional
    public List<NegoFund> saveNegoFund(List<NegoFund> NegoFundList) {
        List<NegoFund> resultNegoFund = new ArrayList<>();
        for (NegoFund negoFunds : NegoFundList) {
            negoFunds.SS_CREATOR = authService.getUserNo();
            negoFunds.SS_OG_NO = authService.getCompanyNo();
            negoFunds.COMPANY_NO = authService.getCompanyNo();
            negoFunds.SS_MODIFIER = authService.getUserNo();
            negoFunds.NEGOTIATION_NO = Negotiation.NEGO_NO;

            NegoFund negoFund = dao.saveNegoFund(negoFunds);
            if (negoFund.SQL_STATE != KEY.SQL_DELETE) {
                //    resultChartCost.add(dao.saveChartCostlist(chartcost));
                resultNegoFund.add(negoFund);
            }
        }
        return resultNegoFund;
    }

}
