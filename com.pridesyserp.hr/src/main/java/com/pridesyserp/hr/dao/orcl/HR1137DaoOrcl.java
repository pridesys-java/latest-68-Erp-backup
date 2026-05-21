/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1137Dao;
import com.pridesyserp.hr.dto.HrCompanyDto;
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
import com.pridesyserp.hr.dao.*;

/**
 *
 * @author LENOVO
 */
@Repository
public class HR1137DaoOrcl implements HR1137Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public HR1137DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public HrCompanyDto saveCompany(HrCompanyDto comDto
    ) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BANK_STATEMENT_SIGNATORY", comDto.BANK_STATEMENT_SIGNATORY);
        params.put("SETTLEMENT_BY", comDto.SETTLEMENT_BY);
        params.put("ID_CARD_SIGN_EMP", comDto.ID_CARD_SIGN_EMP);
        params.put("LEAVE_APP_TO_EMP", comDto.LEAVE_APP_TO_EMP);
        params.put("COMPANY_NO", comDto.COMPANY_NO);
        params.put("SS_CREATED_ON", comDto.SS_CREATED_ON);
        params.put("SS_OG_NO", comDto.SS_OG_NO);
        params.put("SS_MODIFIER", comDto.SS_MODIFIER);
        params.put("EMP_NO", comDto.EMP_NO);
        params.put("EMP_NAME", comDto.EMP_NAME);
        params.put("BANK_STATEMENT_SIGNATORY_NAME", comDto.BANK_STATEMENT_SIGNATORY_NAME);
        params.put("COMPANY_NAME", comDto.COMPANY_NAME);
        params.put("COMPANY_ALIAS", comDto.COMPANY_ALIAS);
        params.put("ID_CARD_SIGN_EMP_NAME", comDto.ID_CARD_SIGN_EMP_NAME);
        params.put("LEAVE_APP_TO_EMP_NAME", comDto.LEAVE_APP_TO_EMP_NAME);
        params.put("SETTLEMENT_BY_NAME", comDto.SETTLEMENT_BY_NAME);
        params.put("COMPANY_NAME_ID_CARD", comDto.COMPANY_NAME_ID_CARD);
        params.put("EMERGENCY_CONTACT_ID_CARD", comDto.EMERGENCY_CONTACT_ID_CARD);
        params.put("PS_NODE_ID", comDto.PS_NODE_ID);
    //       params.put("SS_COMPANY_NO", comDto.SS_COMPANY_NO);

        if (comDto.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append(" UPDATE SA_COMPANY");
            sql.append(" SET ID_CARD_SIGN_EMP = :ID_CARD_SIGN_EMP,");
            sql.append(" SETTLEMENT_BY = :SETTLEMENT_BY,");
            sql.append(" LEAVE_APP_TO_EMP = :LEAVE_APP_TO_EMP,");
            sql.append(" BANK_STATEMENT_SIGNATORY = :BANK_STATEMENT_SIGNATORY,");
            sql.append(" COMPANY_NAME_ID_CARD = :COMPANY_NAME_ID_CARD,");
            sql.append(" EMERGENCY_CONTACT_ID_CARD = :EMERGENCY_CONTACT_ID_CARD,");
            sql.append(" SS_OG_NO = :SS_OG_NO,");
            //  sql.append(" SS_CREATED_ON = :SS_CREATED_ON,");
            sql.append(" SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            sql.append(" WHERE COMPANY_NO = :COMPANY_NO");

            //sql.append(" SELECT BRANCH_NAME FROM AC_BANK WHERE BANK_NO  = :SUBBANK_OF");
            db.update(sql.toString(), params);
        }
        return comDto;
    }
}
