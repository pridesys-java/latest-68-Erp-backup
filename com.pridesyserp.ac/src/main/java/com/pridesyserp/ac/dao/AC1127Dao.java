/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import com.pridesyserp.ac.model.RealPiDist;
import java.sql.Date;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1127Dao extends BaseDao {

   

    Negotiation saveNegotiation(Negotiation negotiation);

    NegoDtl saveNegoDtl(NegoDtl negoDtl);

    RealPiDist saveRealPiDist(RealPiDist realPiDist);

    NegoFund saveNegoFund(NegoFund negoFund);

    
    void updateNegotiation(Date postDate, Long negoNo);

    void removeNegoFund(Long negoNo);

    void updateNegotiationByNegoNo(Long negoNo);

   
    String negoDelete(String negoNo);

    Map saveRealPIDist(Long custAccNo, Long accNo, Date negoDate, Long negoNo, Long salesContracNo,
            Double dr, Double cr, Long fundDistributionNo, String bankRefNo, Long custNo, Long costNo, String negoDesc,
            Long currencNo, Double exchangeRate, Long companyNo, Long empNo);
    
    Map savePostVoucher(NegoFund master);
    
    Map procGetNegoDescr(NegoFund master);
}
