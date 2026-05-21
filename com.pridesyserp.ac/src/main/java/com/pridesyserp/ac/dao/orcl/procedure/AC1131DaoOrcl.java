/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1131Dao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1131DaoOrcl implements AC1131Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    AuthService auth;

    @Autowired
    SpRepo spRepo;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1131DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    
    
    @Override
    public Map procApproveReq(Long moneyReqNo, Long appsetrNo, Double statusNo, Long reqFrom, 
    Long groupFlag,String remarks, Double grandTotal, Long approvedAmt, Long companyNo ) {
        Map<String, Object> param = new HashMap();
        param.put("P_MONEYREQ_NO", moneyReqNo);
        param.put("P_APPSET_NO", appsetrNo);
        param.put("P_STATUS_NO", statusNo);
        param.put("P_REQ_FROM", reqFrom);
        param.put("P_GROUP_FLAG", groupFlag);
        param.put("P_REMARKS", remarks);
        param.put("P_GRAND_TOTAL", grandTotal);
        param.put("P_APPROVED_AMT", approvedAmt);
        param.put("P_COMPANY_NO", companyNo);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());
       

        Map result = spRepo.callProcedure(null, "PS_AC1131_MONEYREQ_ST_UPDATE", param);
        return result;
    }


  
    

}
