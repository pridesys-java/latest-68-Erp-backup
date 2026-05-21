/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1036Dao;
import java.sql.Types;
import com.pridesyserp.core.utils.ParserUtils;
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
 * @author pridesys
 */
@Repository
public class AC1036DaoOrcl implements AC1036Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1036DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }
    // common/get-business-areas/getBusinessAreas/BusinessAreaForGL(5)  BA
    // common/get-chart-of-accounts/getChartOfAccounts/CoaForTC(16),   Accounts
    //common/get-cost-centers/getCostCenters()/CostCenterForALL(20) cos center
    //List getChequeNo()  common

    @Override
    public List getSearchData(String vId, String narration, String stDate, String endDate,
            Long accNo, Long cheque, String bkName, Long costNo, Long baNo, Integer chkBa) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_AC1036_GET_SEARCH_DATA");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_V_ID", vId, Types.VARCHAR)
                .addValue("P_NARRATION", narration, Types.VARCHAR)
                .addValue("P_ST_DATE", ParserUtils.toDate(stDate), Types.DATE)
                .addValue("P_END_DATE", ParserUtils.toDate(endDate), Types.DATE)
                .addValue("P_ACC_NO", accNo, Types.BIGINT)
                .addValue("P_CHEQUE", cheque, Types.VARCHAR)
                .addValue("P_BK_NAME", bkName, Types.VARCHAR)
                .addValue("P_COST_NO", costNo, Types.BIGINT)
                .addValue("P_BA_NO", baNo, Types.BIGINT)
                .addValue("P_CHK_BA", chkBa, Types.BIGINT);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));
//        FG_AC1036_GET_SEARCH_DATA (
//   P_V_ID          VARCHAR2,
//   P_NARRATION     VARCHAR2,
//   P_ST_DATE       DATE,
//   P_END_DATE      DATE,
//   P_ACC_NO        NUMBER,
//   P_CHEQUE        VARCHAR,
//   P_BK_NAME       VARCHAR2,
//   P_COST_NO       NUMBER,
//   P_BA_NO         NUMBER,
//   P_CHK_BA        NUMBER,
//   G_COMPANY_NO    NUMBER,
//   G_USER_NO       NUMBER)
    }

}
