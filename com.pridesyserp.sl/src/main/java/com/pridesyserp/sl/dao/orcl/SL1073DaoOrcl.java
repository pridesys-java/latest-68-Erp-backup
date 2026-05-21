/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sl.dao.SL1073Dao;
import com.pridesyserp.sl.jpa.entity.SlPi;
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
public class SL1073DaoOrcl implements SL1073Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SL1073DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map saveApproveFlag(SlPi master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", master.PI_NO);
        param.put("P_CONTRACT_NO", master.CONTRACT_NO);
        param.put("P_SUM_ALL", master.SUM_ALL);
        param.put("P_CHECK_FLAG", master.CHECK_FLAG);
        param.put("P_AMENDMENT_NO", master.AMENDMENT_NO);
        param.put("P_APPROVE_FLAG", master.APPROVE_FLAG);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL1011_APPROVE_FLAG", param);
        return result;

    }

    @Override
    public Map procCreateLc(SlPi master) {

        Map<String, Object> param = new HashMap();
        param.put("P_PI_NO", master.PI_NO);
        param.put("P_LC_NO", master.LC_NO);
        param.put("P_BANK_NAME", master.BANK_NAME);
        param.put("P_DOC_DATE", master.DOC_DATE);
        
        param.put("G_COMPANY_NO", auth.getCompanyNo());
        param.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_SL_PROC_INSERT_LC", param);
        return result;

    }
}
