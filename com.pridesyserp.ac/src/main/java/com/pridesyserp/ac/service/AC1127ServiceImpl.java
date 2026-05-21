/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;


import com.pridesyserp.ac.dao.AC1127Dao;
import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import com.pridesyserp.ac.model.RealPiDist;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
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
public class AC1127ServiceImpl implements AC1127Service {
    
     private AuthService authService;
    private AC1127Dao dao;

    @Autowired
    public AC1127ServiceImpl(AuthService _authService, AC1127Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }
   
     @Transactional
    public Negotiation saveNegotiation(Negotiation nego) {
        nego.SS_CREATOR = authService.getUserNo();
        nego.SS_OG_NO = authService.getCompanyNo();
        nego.SS_MODIFIER = authService.getUserNo();
        nego.COMPANY_NO = authService.getCompanyNo();
        //chart = dao.saveChart(chart);
      //   public static Long ACCNO;
         nego.ACCNO = nego.ACC_NO;
        nego.NEGODATE = nego.NEGOTIATION_DATE;
        nego.SALESCONTRACTNO = nego.SALESCONTRACT_NO;
        nego.BANKREFNO = nego.BANK_REF_NO;
        nego.CUSTOMERNO = nego.CUSTOMER_NO;
        nego.COSTNO = nego.COST_NO;
        nego.NEGOESCR = nego.NEGOTIATION_DESCR;
        nego.NEGEXCHANGERATE = nego.NEG_EXCHANGE_RATE;
    
    
        if (nego.SQL_STATE != KEY.SQL_DELETE) {

            nego = dao.saveNegotiation(nego);
        }

        if (nego.negoDtl != null) {
            nego.negoDtl = this.saveNegoDtl(nego.negoDtl);
        }

         if (nego.negoFundList != null) {
            nego.negoFundList = this.saveNegoFund(nego.negoFundList);
            
             
        }

        

        return nego;
    }
    
     // @Transactional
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
    //  @Transactional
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
                resultNegoFund.add(negoFund);
            }
             Negotiation.DR=negoFunds.DR;
             Negotiation.CR=negoFunds.CR;
             Negotiation.FUND_DISTRIBUTION_NO=negoFunds.FUND_DISTRIBUTION_NO;
             Negotiation.ACOUNT_NO=negoFunds.ACC_NO;
             Negotiation.CURR_NO=negoFunds.CURRENCY_NO;
            // Negotiation.=negoFunds.ACC_NO;
             
            
             Long custAccNo = Negotiation.ACCNO;
             Long AccNo = Negotiation.ACOUNT_NO;
             Date negoDate = Negotiation.NEGODATE;
             Long negoNo = Negotiation.NEGO_NO;
             Long salesContractNo = Negotiation.SALESCONTRACTNO;
             Double dr = Negotiation.DR;
             Double cr = Negotiation.CR;
             //Long dr1 = nego.negoFundList.get(index);
             Long currencyNo = Negotiation.CURR_NO;
             Long fundDistributionNo = Negotiation.FUND_DISTRIBUTION_NO;
             String bankRefNo = Negotiation.BANKREFNO;
             Long custNo = Negotiation.CUSTOMERNO;
             Long costNo = Negotiation.COSTNO;
             String negoDesc = Negotiation.NEGOESCR;
             Long companyNo = authService.getCompanyNo();
             Double exchangeRate = Negotiation.NEGEXCHANGERATE;
           dao.saveRealPIDist(custAccNo,AccNo, negoDate, negoNo, salesContractNo, 
           dr,  cr, fundDistributionNo,bankRefNo,  custNo, costNo, negoDesc,
           currencyNo,  exchangeRate,  companyNo,  authService.getUserNo());      
             
             
        }
        return resultNegoFund;
    }
    
    @Transactional
    public List<RealPiDist> saveRealPiDist(List<RealPiDist> realPiDist) {
        for (RealPiDist rPiDist : realPiDist) {
            rPiDist.SS_CREATOR = authService.getUserNo();
            rPiDist.SS_OG_NO = authService.getCompanyNo();
            rPiDist.COMPANY_NO = authService.getCompanyNo();
            rPiDist.SS_MODIFIER = authService.getUserNo();
            RealPiDist realPiDst = dao.saveRealPiDist(rPiDist);

            if (realPiDst.SQL_STATE != KEY.SQL_DELETE) {
                dao.saveRealPiDist(realPiDst);
            }

        }
        return realPiDist;
    }
    
      @Transactional
    public List<NegoFund> saveNegoFundList(List<NegoFund> NegoFundList) {
        List<NegoFund> resultNegoFund = new ArrayList<>();
        for (NegoFund negoFunds : NegoFundList) {
            negoFunds.SS_CREATOR = authService.getUserNo();
            negoFunds.SS_OG_NO = authService.getCompanyNo();
            negoFunds.COMPANY_NO = authService.getCompanyNo();
            negoFunds.SS_MODIFIER = authService.getUserNo();
         
            NegoFund negoFund = dao.saveNegoFund(negoFunds);
            if (negoFund.SQL_STATE != KEY.SQL_DELETE) {           
                resultNegoFund.add(negoFund);
            }
             
             
             
        }
        return resultNegoFund;
    }
}
       

