/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1128Service {

  
    Negotiation saveNegotiation(Negotiation nego);

    List<NegoDtl> saveNegoDtl(List<NegoDtl> NegosDtl);

    List<NegoFund> saveNegoFund(List<NegoFund> NegoFundList);
}