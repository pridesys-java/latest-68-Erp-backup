/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1128Dao extends BaseDao {

  
    Negotiation saveNegotiation(Negotiation negotiation);

    NegoDtl saveNegoDtl(NegoDtl negoDtl);

    NegoFund saveNegoFund(NegoFund negoFund);

    
    void removeNegoFund(Long negoNo);

    void updateNegotiation(Date postDate, Long negoNo);

    void updateNegotiationByNegoNo(Long negoNo);
    String negoDelete(String negoNo);
}

