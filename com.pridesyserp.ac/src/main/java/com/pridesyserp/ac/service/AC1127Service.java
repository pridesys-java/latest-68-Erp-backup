/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import com.pridesyserp.ac.model.RealPiDist;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface AC1127Service {

    Negotiation saveNegotiation(Negotiation nego);

    List<NegoDtl> saveNegoDtl(List<NegoDtl> NegosDtl);

    List<NegoFund> saveNegoFund(List<NegoFund> NegoFundList);

    List<RealPiDist> saveRealPiDist(List<RealPiDist> realPiDist);
    
    List<NegoFund> saveNegoFundList(List<NegoFund> NegoFundList);
}
