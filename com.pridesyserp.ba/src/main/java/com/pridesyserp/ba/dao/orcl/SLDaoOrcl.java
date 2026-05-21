/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.SLDao;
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
public class SLDaoOrcl implements SLDao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public SLDaoOrcl(NamedParameterJdbcTemplate _db) {
        db = _db;
    }

    @Override
    public List getTopCustomer(String startDate, String endDate, Long companyNo, String rank) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9011_GET_TOP_CUSTOMERS");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

    @Override
    public List getTopProduct(String startDate, String endDate, Long companyNo, String rank) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9012_GET_TOP_PRODUCT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopSalesPersonByOrder(String startDate, String endDate, Long companyNo, String rank) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9013_GET_TOP_SALES_PERSON");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_RANK", rank, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopSalesPersonByDc(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9014_SALES_PERSON_BY_DC");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getDeliveryAmountByOrder(String startDate, String endDate, Long companyNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9015_DELIVERY_AMT_BY_ORDR");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

}
