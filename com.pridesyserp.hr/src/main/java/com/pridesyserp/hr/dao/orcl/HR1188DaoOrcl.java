/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1188Dao;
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
public class HR1188DaoOrcl implements HR1188Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public HR1188DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procHodAdd(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVREQ_NO", Long.parseLong(data.get("P_LOANADVREQ_NO").toString()));
        param.put("P_HOD_EMP_NO", Long.parseLong(data.get("P_HOD_EMP_NO").toString()));
        param.put("P_HOD_EMP_NO_SUBMIT_CHECK", Long.parseLong(data.get("P_HOD_EMP_NO_SUBMIT_CHECK").toString()));
        param.put("P_LOANADVREQ_STATUS", data.get("P_LOANADVREQ_STATUS").toString());
        param.put("P_COMMENT", data.get("P_COMMENT").toString());

        Map result = spRepo.callProcedure(null, "PS_HR1188_HOD_ADD", param);

        return result;
    }

    @Override
    public Map procHodReject(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_LOANADVREQ_NO", Long.parseLong(data.get("P_LOANADVREQ_NO").toString()));
        param.put("P_HOD_EMP_NO", Long.parseLong(data.get("P_HOD_EMP_NO").toString()));
        param.put("P_HOD_EMP_NO_REJECT_CHECK", Long.parseLong(data.get("P_HOD_EMP_NO_REJECT_CHECK").toString()));
        param.put("P_LOANADVREQ_STATUS", data.get("P_LOANADVREQ_STATUS").toString());
        param.put("P_COMMENT", data.get("P_COMMENT").toString());

        Map result = spRepo.callProcedure(null, "PS_HR1188_HOD_REJECT", param);

        return result;
    }

}
