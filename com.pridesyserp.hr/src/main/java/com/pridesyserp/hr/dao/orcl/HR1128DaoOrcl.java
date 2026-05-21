/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1128Dao;
import com.pridesyserp.hr.jpa.repo.HrSchedulepolRepo;
import java.sql.Date;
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
public class HR1128DaoOrcl implements HR1128Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    HrSchedulepolRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    public HR1128DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map processAttnBonus(Date pDate) {

        Map<String, Object> pram = new HashMap();

        pram.put("P_PROCESS_DATE", pDate);
        pram.put("P_MSG", null);
        pram.put("G_COMPANY_NO", auth.getCompanyNo());
        pram.put("G_USER_NO", auth.getUserNo());

        Map result = spRepo.callProcedure(null, "PS_HR1128_ATTN_BONUS_PROCESS", pram);
        return result;
    }
}
