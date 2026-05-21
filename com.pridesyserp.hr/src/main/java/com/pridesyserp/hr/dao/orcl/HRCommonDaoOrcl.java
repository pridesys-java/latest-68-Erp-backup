/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HRCommonDao;
import java.sql.Types;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class HRCommonDaoOrcl implements HRCommonDao{
    
 private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public HRCommonDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

 @Override
    public List getChangeBusinessUnit(Long userNo, Long companyNo, String privNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_ACCOMMON_CHANGE_BU");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PRIV_NO", privNo, Types.VARCHAR)
                .addValue("P_USER_NO", userNo, Types.BIGINT)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }
    
     @Override
    public List getConig() {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_ACCOMMON_MULTICOMPANY_COST");
        SqlParameterSource in = new MapSqlParameterSource();
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    
}
