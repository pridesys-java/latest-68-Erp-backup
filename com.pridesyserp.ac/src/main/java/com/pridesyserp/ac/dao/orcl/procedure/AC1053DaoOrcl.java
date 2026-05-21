/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1053Dao;
import com.pridesyserp.ac.model.BudgetTransfer;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.sql.Types;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1053DaoOrcl implements AC1053Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;
    @Autowired
    @Lazy
    private KeyDao keyDao;

    @Autowired
    public AC1053DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

   

    @Override
    public BudgetTransfer saveBudgetTransfer(BudgetTransfer budgetTransfer) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("BUDGETTRANS_NO", budgetTransfer.BUDGETTRANS_NO);
        parms.put("BUDGETTRANS_ID", budgetTransfer.BUDGETTRANS_ID);
        parms.put("PERIOD_NO", budgetTransfer.PERIOD_NO);
        parms.put("FROM_BU_NO", budgetTransfer.FROM_BU_NO);
        parms.put("FROM_BUDGET_NO", budgetTransfer.FROM_BUDGET_NO);

        parms.put("TO_BU_NO", budgetTransfer.TO_BU_NO);
        parms.put("TO_BUDGET_NO", budgetTransfer.TO_BUDGET_NO);
        parms.put("FROM_ACC_NO", budgetTransfer.FROM_ACC_NO);

        parms.put("SUBMIT_BY", budgetTransfer.SUBMIT_BY);
        parms.put("SUBMIT_DATE", budgetTransfer.SUBMIT_DATE);
        parms.put("TRANSFER_DATE", budgetTransfer.TRANSFER_DATE);
        parms.put("TRANSFER_TYPE", budgetTransfer.TRANSFER_TYPE);

        parms.put("SS_CREATOR", budgetTransfer.SS_CREATOR);
        parms.put("SS_CREATED_ON", budgetTransfer.SS_CREATED_ON);
        parms.put("SS_MODIFIER", budgetTransfer.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", budgetTransfer.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", budgetTransfer.SS_OG_NO);
        parms.put("COMPANY_NO", budgetTransfer.COMPANY_NO);
        parms.put("SS_UPLOADED_ONBYTE", budgetTransfer.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", budgetTransfer.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", budgetTransfer.SS_IS_UPLOADED);

        if (budgetTransfer.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            //Map<String, Object> params1 = new HashMap<>();
            //budgetTransfer.BUDGETTRANS_NO = db.queryForObject(" SELECT S_AC_BUDGETTRANSFER.NEXTVAL  FROM DUAL ", params1, String.class);
           budgetTransfer.BUDGETTRANS_NO = String.valueOf(keyDao.getPk("AC_BUDGETTRANSFER"));
            parms.put("BUDGETTRANS_NO", budgetTransfer.BUDGETTRANS_NO);
           sql.append("    INSERT INTO AC_BUDGETTRANSFER (");
            sql.append("    BUDGETTRANS_NO,");
            sql.append("    BUDGETTRANS_ID,");
            sql.append("    PERIOD_NO,");
            sql.append("    FROM_BU_NO,");
            sql.append("    FROM_BUDGET_NO,");
            sql.append("    TO_BU_NO,");
            sql.append("    TO_BUDGET_NO,");
            sql.append("    FROM_ACC_NO,");
            sql.append("    SUBMIT_BY, ");
            sql.append("    SUBMIT_DATE,");
            sql.append("    TRANSFER_DATE,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    TRANSFER_TYPE )");
            sql.append("    VALUES ( :BUDGETTRANS_NO,");
            sql.append("    :BUDGETTRANS_ID,");
            sql.append("    :PERIOD_NO,");
            sql.append("    :FROM_BU_NO,");
            sql.append("    :FROM_BUDGET_NO,");
            sql.append("    :TO_BU_NO,");
            sql.append("    :TO_BUDGET_NO,");
            sql.append("    :FROM_ACC_NO,");
            sql.append("    :SUBMIT_BY,");
            sql.append("   SYSDATE,");
            sql.append("   SYSDATE,");
             sql.append("   :SS_CREATOR,");
             sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :TRANSFER_TYPE )");
            db.update(sql.toString(), parms);
            budgetTransfer.SQL_STATE = KEY.SQL_UPDATE;

            //   db.update(sql.toString(), parms);
        } else if (budgetTransfer.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("    UPDATE AC_BUDGETTRANSFER SET");
            sql.append("    BUDGETTRANS_ID = :BUDGETTRANS_ID,");
            sql.append("    PERIOD_NO = :PERIOD_NO,");
            sql.append("    FROM_BU_NO = :FROM_BU_NO,");
            sql.append("    FROM_BUDGET_NO = :FROM_BUDGET_NO,");
            sql.append("    TO_BU_NO = :TO_BU_NO,");
            sql.append("    TO_BUDGET_NO = :TO_BUDGET_NO,");
            sql.append("    FROM_ACC_NO = :FROM_ACC_NO,");
            sql.append("    SUBMIT_BY  = :SUBMIT_BY,  ");
            sql.append("    SUBMIT_DATE= :SUBMIT_DATE,");
            sql.append("    TRANSFER_DATE = :TRANSFER_DATE,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    TRANSFER_TYPE = :TRANSFER_TYPE");
            sql.append("    WHERE BUDGETTRANS_NO = :BUDGETTRANS_NO");
            db.update(sql.toString(), parms);

        } else if (budgetTransfer.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_BUDGETTRANSFER  WHERE BUDGETTRANS_NO =:BUDGETTRANS_NO ");
            db.update(sql.toString(), parms);
        }

        return budgetTransfer;
    }

    @Override
    @Transactional
    public Map createBudgetNotice(Long budgetTransferNo, Long fromBuNo, Long toBuNo, Long fromAccno, Double trnAmt, Long empNo, Long companyNo, String empName) {

        SimpleJdbcCall call1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call1.execute(in1);

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("p_budget_notice");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_budgettrans_no", budgetTransferNo, Types.BIGINT)
                .addValue("p_from_bu_no", fromBuNo, Types.BIGINT)
                .addValue("p_to_bu_no", toBuNo, Types.BIGINT)
                .addValue("p_from_acc_no", fromAccno, Types.BIGINT)
                .addValue("p_trn_amt", trnAmt, Types.DOUBLE)
                .addValue("p_emp_no", empNo, Types.BIGINT)
                .addValue("p_company_no", companyNo, Types.BIGINT)
                .addValue("p_emp_name", empName, Types.VARCHAR);

        Map<String, Object> result = call.execute(in);
        return result;
    }

}
