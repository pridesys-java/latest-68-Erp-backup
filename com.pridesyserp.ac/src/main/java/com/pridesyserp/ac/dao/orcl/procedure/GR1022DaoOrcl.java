/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.GR1022Dao;
import com.pridesyserp.ac.model.Appprivilege;
import com.pridesyserp.ac.model.Appset;
import com.pridesyserp.ac.model.AppsetDtl;
import com.pridesyserp.ac.model.Appuser;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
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
public class GR1022DaoOrcl implements GR1022Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private KeyDao keyDao;
    @Autowired
    SpRepo spRepo;

    @Autowired
    public GR1022DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public String getSlNogotiationId(String submenuId, String tableName, String columnName) {

        Map<String, Object> params = new HashMap<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT F_COM_PKID (");
        sql.append(" G_COMPANY_NO => 1,");
        sql.append(" G_USER_NO  => 1,");
        sql.append(" P_SUBMENU_ID => '" + submenuId + "',");
        sql.append(" P_TAB_NAME => '" + tableName + "',");
        sql.append(" P_COL_NAME => '" + columnName);
        sql.append("' ) ID FROM DUAL");

        String negotiationId = db.queryForObject(sql.toString(), new HashMap<>(), String.class);
        return negotiationId;
    }

}
