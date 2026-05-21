/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1151Dao;
import com.pridesyserp.hr.jpa.entity.HrElPayment;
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
public class HR1151DaoOrcl implements HR1151Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1151DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }


 @Override
    public Map processGetCopy(HrElPayment data) {

        Map<String, Object> param = new HashMap();
        param.put("P_EMP_LIST_NO", data.EMP_LIST_NO);
        param.put("P_MST_TRAN_NO", data.MST_TRAN_NO);
        param.put("P_GROSS_TYPE", data.GROSS_TYPE);
        param.put("P_END_DATE",  data.END_DATE);
        param.put("P_HR_LEAVE_HOUR",  data.HR_LEAVE_HOUR);      
        Map result = spRepo.callProcedure(null, "PG_HR1151_COPY_ONE", param);
        return result;

    }
}
