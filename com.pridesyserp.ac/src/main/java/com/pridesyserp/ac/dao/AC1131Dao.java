/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Moneyreq;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1131Dao {
    
Map procApproveReq(Long moneyReqNo, Long appsetrNo, Double statusNo, Long reqFrom, 
    Long groupFlag,String remarks, Double grandTotal, Long approvedAmt, Long companyNo );

  
}

