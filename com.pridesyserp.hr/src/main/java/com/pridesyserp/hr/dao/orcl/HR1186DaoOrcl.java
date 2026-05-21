/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1186Dao;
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
public class HR1186DaoOrcl implements HR1186Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1186DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procHodAdd(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVREQ_NO", Long.parseLong(data.get("LOANADVREQ_NO").toString()));
        param.put("P_LOANADVREQ_COM_NO", Long.parseLong(data.get("LOANADVREQ_COM_NO").toString()));
        param.put("P_COMMITEE_SUBMIT", Long.parseLong(data.get("COMMITEE_SUBMIT").toString()));
        param.put("P_PARTIAL_AMT", Long.parseLong(data.get("PARTIAL_AMT").toString()));
        param.put("P_PARTIAL_PCT", Long.parseLong(data.get("PARTIAL_PCT").toString()));
        param.put("P_SUGGESTED_AMT", Long.parseLong(data.get("SUGGESTED_AMT").toString()));
     
        return spRepo.callProcedure(null, "PS_HR1186_LOANADVREQ_SUBMIT", param);
    }

    @Override
    public Map procHodReject(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVREQ_NO", Long.parseLong(data.get("LOANADVREQ_NO").toString()));
        param.put("P_LOANADVREQ_COM_NO", Long.parseLong(data.get("LOANADVREQ_COM_NO").toString()));
        param.put("P_LOANADVREQ_STAT", data.get("LOANADVREQ_STAT").toString());
        param.put("P_COMMITEE_REJECT", Long.parseLong(data.get("COMMITEE_REJECT").toString()));
     
        return spRepo.callProcedure(null, "PS_HR1186_LOANADVREQ_REJECT", param);
    }

}
