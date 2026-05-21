/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1155Dao;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1155DaoOrcl implements HR1155Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1155DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }


    @Override
    @Transactional
    public Map processApproval(HrAttnReq data) {

        Map<String, Object> param = new HashMap();
        param.put("P_ATTN_REQ_NO", data.ATTN_REQ_NO);
        param.put("P_STATUS_NO", data.STATUS_NO);
        param.put("P_REMARKS", data.REMARKS);
        param.put("P_EMP_NO", data.EMP_NO);
        param.put("P_BU_NO",  data.BU_NO);        

        Map result = spRepo.callProcedure(null, "PS_HR1155_REQSTATUS_UPDATE", param);
        return result;

    }
    
    
    @Override
    public Map processUpdateData(Long attnreqNo, Long statusNo, String remarks, Long empNo, Long buNo) {

        Map<String, Object> param = new HashMap();
        param.put("P_ATTN_REQ_NO", attnreqNo);
        param.put("P_STATUS_NO", statusNo);
        param.put("P_REMARKS", remarks);
        param.put("P_EMP_NO", empNo);
        param.put("P_BU_NO", buNo);
    

        Map result = spRepo.callProcedure(null, "PS_HR1155_REQSTATUS_UPDATE", param);
        return result;

    }
    
}
