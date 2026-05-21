/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ba.dao.orcl;

import com.pridesyserp.ba.dao.BMDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author AZIZ
 */
@Repository
public class BMDaoOrcl implements BMDao {

    @Autowired
    private JdbcTemplate dbTemplate;

    @Override
    public List getLineStatus() {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_1064_GET_LINE_STATUS");
        SqlParameterSource in = new MapSqlParameterSource();
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

    @Override
    public List getLoomingMachineStatus() {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_1065_LOOMING_MACHINE_STTS");
        SqlParameterSource in = new MapSqlParameterSource();
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

    @Override
    public List getMachineStatus() {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_1066_GET_MACHINE_STATUS");
        SqlParameterSource in = new MapSqlParameterSource();
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

    }

    @Override
    public Map getMachineStatusDtl(String machineName) {
        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("P_BA_1066_GET_MACHINE_STS_DTL");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_MACHINE_NAME", machineName, Types.VARCHAR);
        return ParserUtils.getFirstMapFromFirstListFromMap(jdbcCall.execute(in));

    }

}
