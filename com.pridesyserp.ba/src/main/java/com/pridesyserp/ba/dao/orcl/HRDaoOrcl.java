/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.HRDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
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
 *   @author AZIZ
 */
@Repository
public class HRDaoOrcl implements HRDao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public HRDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map getAttendanceStatus(String periodDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9911_GET_ATTENDANCE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_DATE", ParserUtils.toDate(periodDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
         return ParserUtils.getFirstMapFromFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getMonthlyAttendance(String periodDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9912_MONTHLY_ATTENDANCE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_MONTH", ParserUtils.toDate(periodDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getLeaveAttendence(String periodDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9913_LEAVE_ATTENDANCE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_DATE", ParserUtils.toDate(periodDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
         return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

}
