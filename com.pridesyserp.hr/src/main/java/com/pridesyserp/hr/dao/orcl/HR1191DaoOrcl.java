/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1186Dao;
import com.pridesyserp.hr.dao.HR1191Dao;
import com.pridesyserp.hr.jpa.entity.HrAttendance;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1191DaoOrcl implements HR1191Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1191DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procApprove(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVOFF_ORDER_NO", Long.parseLong(data.get("P_LOANADVOFF_ORDER_NO").toString()));
        param.put("P_LOANADVOFF_STAT", data.get("P_LOANADVOFF_STAT").toString());
     
        Map result = spRepo.callProcedure(null, "PS_HR1191_APPROVE", param);

        return result;
    }

    @Override
    public Map procSendToApproval(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVOFF_ORDER_NO", Long.parseLong(data.get("P_LOANADVOFF_ORDER_NO").toString()));
        param.put("P_SEND_APPROVAL", Long.parseLong(data.get("P_SEND_APPROVAL").toString()));
     
        Map result = spRepo.callProcedure(null, "PS_HR1191_SEND_APPROVAL", param);

        return result;
    }


}
