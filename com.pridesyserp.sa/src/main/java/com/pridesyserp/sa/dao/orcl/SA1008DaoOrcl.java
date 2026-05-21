/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import com.pridesyserp.sa.dao.SA1008Dao;
import com.pridesyserp.sa.dto.Sa1008Dto;
import java.util.List;

/**
 *
 * @author ASIF AHMED (17-Jan-2022)
 */
@Repository
public class SA1008DaoOrcl implements SA1008Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public SA1008DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map userPrivilege(Sa1008Dto data) {
        Map<String, Object> param = new HashMap();
//        params.put("P_ROLE_NO", Long.parseLong(data.get("ROLE_NO").toString()));
//        params.put("P_EMP_LIST", data.get("EMP_LIST"));

                param.put("P_USER_NOS", data.P_USER_NOS);
                param.put("P_ROLE_NOS", data.P_ROLE_NOS);
                param.put("P_OBJECT_NOS", data.P_OBJECT_NOS);
                param.put("P_COMPANY_NOS", data.P_COMPANY_NOS);
                param.put("P_PRIV_TYPE", data.P_PRIV_TYPE);

        Map result = spRepo.callProcedure(null, "PS_SA1008_USER_PRIV_REVOKED", param);

//        try {
//            result.put("P_OUT_REF", getClobString((Clob) result.get("P_OUT_REF")));
//        } catch (IOException | SQLException e) {
//            System.out.println(e);
//        }
        return result;
    }

    @Override
    public Map grantPrivilege(Sa1008Dto data) {
        Map<String, Object> param = new HashMap();
//        params.put("P_ADMIN_PRIV", Long.parseLong(data.get("ADMIN_PRIV").toString()));
//        params.put("P_EMP_LIST", data.get("EMP_LIST"));

                param.put("P_USER_NOS", data.P_USER_NOS);
                param.put("P_ROLE_NOS", data.P_ROLE_NOS);
                param.put("P_OBJECT_NOS", data.P_OBJECT_NOS);
                param.put("P_COMPANY_NOS", data.P_COMPANY_NOS);
                param.put("P_PRIV_TYPE", data.P_PRIV_TYPE);

        Map result = spRepo.callProcedure(null, "PS_SA1008_GRANT_PRIVELEDGE", param);

//        try {
//            result.put("P_OUT_REF", getClobString((Clob) result.get("P_OUT_REF")));
//        } catch (IOException | SQLException e) {
//            System.out.println(e);
//        }
        return result;
    }

    @Override
    public Map changePassword(Sa1008Dto data) {
        Map<String, Object> param = new HashMap();
//        params.put("P_SUBMENU_NO", Long.parseLong(data.get("SUBMENU_NO").toString()));
//        params.put("P_EMP_LIST", data.get("EMP_LIST"));
                param.put("P_USER_NOS", data.P_USER_NOS);
                param.put("P_ROLE_NOS", data.P_ROLE_NOS);
                param.put("P_OBJECT_NOS", data.P_OBJECT_NOS);
                param.put("P_COMPANY_NOS", data.P_COMPANY_NOS);
                param.put("P_PRIV_TYPE", data.P_PRIV_TYPE);

        Map result = spRepo.callProcedure(null, "PS_SA1008_CHANGE_PASSWORD", param);

//        try {
//            result.put("P_OUT_REF", getClobString((Clob) result.get("P_OUT_REF")));
//        } catch (IOException | SQLException e) {
//            System.out.println(e);
//        }
        return result;
    }

    public static String getClobString(Clob clob) throws SQLException, IOException {
        BufferedReader stringReader = new BufferedReader(
                clob.getCharacterStream());
        String singleLine = null;
        StringBuffer strBuff = new StringBuffer();
        while ((singleLine = stringReader.readLine()) != null) {
            strBuff.append(singleLine);
        }
        return strBuff.toString();
    }
}
