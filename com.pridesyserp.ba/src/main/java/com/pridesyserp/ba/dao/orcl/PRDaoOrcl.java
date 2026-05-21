/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.PRDao;
import com.pridesyserp.core.utils.ParserUtils;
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
 * @author AZIZ
 */
@Repository
public class PRDaoOrcl implements PRDao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public PRDaoOrcl(NamedParameterJdbcTemplate _db) {
        db = _db;
    }

    @Override
    public List getMonthlyWeavingProduction(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9411_MONTHLY_WEAVING_PROD");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

}
