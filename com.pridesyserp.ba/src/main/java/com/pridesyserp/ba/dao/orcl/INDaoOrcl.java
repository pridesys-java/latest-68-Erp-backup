/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.INDao;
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
public class INDaoOrcl implements INDao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public INDaoOrcl(NamedParameterJdbcTemplate _db) {
        db = _db;
    }

    @Override
    public List getStoreWiseValuation(String startDate, String endDate) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9901_STORE_WISE_VALUATION");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getItemWiseValuation(String startDate, String endDate) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9902_ITEM_WISE_VALUATION");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopProduct(String startDate, String endDate, Long compnayNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9011_GET_TOP_PRODUCT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", compnayNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }

    @Override
    public List getTopSupplier(String startDate, String endDate, Long compnayNo) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_9012_GET_TOP_SUPPLIER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_START_DATE", ParserUtils.toDate(startDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_COMPANY_NO", compnayNo, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
    }
}
