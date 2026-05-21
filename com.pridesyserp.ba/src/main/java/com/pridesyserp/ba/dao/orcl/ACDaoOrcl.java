/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.ACDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Jubayer
 */
@Repository
public class ACDaoOrcl implements ACDao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public ACDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List getMonthlyPurchase(String startDate, String endDate, Long compnayNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9915_GET_MONTHLY_PURCHASE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_MONTH", startDate, Types.DATE)
                .addValue("P_END_MONTH", endDate, Types.DATE)
                .addValue("P_COMPANY_NO", compnayNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getPayReceiveGraph(String periodDate, Long companyNO, Long sessionID) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9914_GET_PAY_VS_RCV_GRAPH");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_DATE", periodDate, Types.DATE)
                .addValue("P_COMPANY_NO", companyNO, Types.BIGINT)
                .addValue("P_SESSION_ID", sessionID, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getMonthlySales(String startDate, String endDate, Long compnayNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9916_GET_MONTHLY_SALES");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", startDate, Types.DATE)
                .addValue("P_END_DATE", endDate, Types.DATE)
                .addValue("P_COMPANY_NO", compnayNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

}
