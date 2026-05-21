/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1131Dao;
import com.pridesyserp.ac.model.Moneyreq;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1131Service  {
    @Autowired
    private AC1131Dao dao;

    @Transactional
    public Map procApproveReq(Long moneyReqNo, Long appsetrNo, Double statusNo, Long reqFrom, 
    Long groupFlag,String remarks, Double grandTotal, Long approvedAmt, Long companyNo) {
        Map result = dao.procApproveReq( moneyReqNo,  appsetrNo, statusNo, reqFrom, 
     groupFlag, remarks, grandTotal, approvedAmt, companyNo);

        return result;
    }

}
