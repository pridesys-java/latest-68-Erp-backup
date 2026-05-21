/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1143Dao;
import com.pridesyserp.hr.dto.Hr1143Dto;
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
public class HR1143DaoOrcl implements HR1143Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public HR1143DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Hr1143Dto processReload(Hr1143Dto proData) {

        Map<String, Object> pram = new HashMap();
        pram.put("P_EMP_NO", proData.P_EMP_NO);
        pram.put("P_CARD_NO", proData.P_CARD_NO);
        pram.put("P_EMP_ID", proData.P_EMP_ID);
        pram.put("P_JOBTITLE_NO", proData.P_JOBTITLE_NO);
        pram.put("P_EMP_TYPE_NO", proData.P_EMP_TYPE_NO);
        pram.put("P_BU_NO", proData.P_BU_NO);
        pram.put("P_FROM_DATE", proData.P_FROM_DATE);
        pram.put("P_TO_DATE", proData.P_TO_DATE);
        pram.put("P_CTRL_SYNC_WITNOUT_CORR", proData.P_CTRL_SYNC_WITNOUT_CORR);
        pram.put("G_COMPANY_NO", auth.getCompanyNo());
        pram.put("G_USER_NO", auth.getUserNo());

        spRepo.callProcedure(null, "PS_HR1143_RELODE_PROCESS", pram);

        return proData;

    }
}
