/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.hr.dao.HR1244Dao;
import com.pridesyserp.hr.jpa.entity.HrPrlApp;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on August 30, 2022
 */
@Repository
public class HR1244DaoOrcl implements HR1244Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public HR1244DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public String getPrlAppNo(HrPrlApp master) {
        Map<String, Object> param = new HashMap();

        param.put("P_SUBMENU_ID", "HR_1244");
        param.put("P_KEY_VAL", auth.getEmpNo());
        param.put("P_PK_NO", master.PRL_APP_NO);
        param.put("P_JOIN_DATE", null);
        param.put("P_EMP_TYPE", null);
        param.put("P_COMPANY_NO", null);
        param.put("P_TAB_NAME", null);
        param.put("P_COL_NAME", null);
        param.put("P_PREFIX_CHAR", null);
        param.put("P_SYSDATE", null);
        param.put("G_COMPANY_NO", null);
        param.put("G_USER_NO", null);

//        Map result = spRepo.callProcedure(null, "FG_COM_PKID", param);
        String result = "";

        try {
            result = spRepo.callFunctionString("FG_COM_PKID", param);
        } catch (Exception e) {
            System.out.println(e);
        }

        return result;

    }

}
