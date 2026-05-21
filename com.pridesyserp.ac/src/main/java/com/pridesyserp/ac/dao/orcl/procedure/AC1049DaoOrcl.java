/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1049Dao;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1049DaoOrcl implements AC1049Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;
    @Autowired
    private KeyDao keyDao;
    
    @Autowired
    public AC1049DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

   

   

   
    @Override
    public Budget saveBudgets(Budget budget) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BUDGET_NO", budget.BUDGET_NO);
        params.put("ACC_NO", budget.ACC_NO);
        params.put("BUDGET_PERIOD_NO", budget.BUDGET_PERIOD_NO);
        params.put("REMARKS", budget.REMARKS);
        params.put("DESCR", budget.DESCR);
        params.put("BU_NO", budget.BU_NO);
        params.put("AUTOGEN_FLAG", budget.APPROVE_FLAG);
        params.put("APPROVE_BY", budget.APPROVE_BY);
        params.put("STATUS", budget.STATUS);
        params.put("COMMENTS_BU", budget.COMMENTS_BU);
        params.put("COMMENTS_FIN_CHK", budget.COMMENTS_FIN_CHK);
        params.put("COMMENTS_VERIFY", budget.COMMENTS_VERIFY);
        params.put("COMMENTS_APPROVE", budget.COMMENTS_APPROVE);

        params.put("SS_CREATOR", budget.SS_CREATOR);
        params.put("SS_OG_NO", budget.SS_OG_NO);
        params.put("SS_CREATOR", budget.SS_CREATOR);
        params.put("SS_OG_NO", budget.SS_OG_NO);
        params.put("SS_MODIFIER", budget.SS_MODIFIER);
        params.put("COMPANY_NO", budget.COMPANY_NO);

        if (budget.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
          //  Map<String, Object> params1 = new HashMap<>();
           // budget.BUDGET_NO = db.queryForObject(" SELECT S_AC_BUDGET.NEXTVAL  FROM DUAL ", params1, String.class);
           budget.BUDGET_NO = String.valueOf(keyDao.getPk("AC_BUDGET"));            
            params.put("BUDGET_NO", budget.BUDGET_NO);
            sql.append("   INSERT INTO AC_BUDGET (");
            sql.append("   BUDGET_NO,");
            sql.append("   ACC_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   BUDGET_PERIOD_NO,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO,");
            sql.append("   REMARKS,");
            sql.append("   BU_NO,");
            sql.append("   APPROVE_FLAG,");
            sql.append("   APPROVE_BY,");
            sql.append("   STATUS,");
            sql.append("   COMMENTS_BU,");
            sql.append("   COMMENTS_FIN_CHK,");
            sql.append("   COMMENTS_VERIFY,");
            sql.append("   COMMENTS_APPROVE )");
            sql.append("   VALUES ( S_AC_BUDGET.NEXTVAL,");
            sql.append("   :ACC_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :BUDGET_PERIOD_NO,");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO,");
            sql.append("   :REMARKS,");
            sql.append("   :BU_NO,");
            sql.append("   :APPROVE_FLAG,");
            sql.append("   :APPROVE_BY,");
            sql.append("   :STATUS)");

            db.update(sql.toString(), params);
            budget.SQL_STATE = KEY.SQL_UPDATE;

        } else if (budget.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_BUDGET SET ");
            sql.append("   ACC_NO = :ACC_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   BUDGET_PERIOD_NO = :BUDGET_PERIOD_NO,");
           // sql.append("   SS_OG_NO = :SS_OG_NO,");
           // sql.append("   COMPANY_NO = :COMPANY_NO,");
            sql.append("   REMARKS = :REMARKS,");
            sql.append("   BU_NO = :BU_NO,");
            sql.append("   APPROVE_FLAG = :APPROVE_FLAG,");
            sql.append("   APPROVE_BY = :APPROVE_BY,");
            sql.append("   STATUS = :STATUS");
            db.update(sql.toString(), params);

        } else if (budget.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_BUDGET WHERE BUDGET_NO = :BUDGET_NO");
            db.update(sql.toString(), params);
        }
        return budget;
    }

    @Override
    public void removeBudgetApproval(Long budgetNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   DELETE FROM AC_BUDGETAPPROVAL");
        sql.append("   WHERE BUDGET_NO = :P_BUDGET_NO ");
        sql.append("   AND STEP_NO = 2");
        params.put("P_BUDGET_NO", budgetNo);
        db.update(sql.toString(), params);
    }

    @Override
    public BudgetApproval saveBudgetApproval(BudgetApproval bdApproval, String budgetNo) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("APPROVAL_NO", bdApproval.APPROVAL_NO);
        params.put("EMP_NO", bdApproval.EMP_NO);
        params.put("APRV_FLAG", bdApproval.APRV_FLAG);
        params.put("DESCR", bdApproval.DESCR);
        params.put("BUDGET_NO", budgetNo);//bdApproval.BUDGET_NO);
        params.put("STEP_NO", bdApproval.STEP_NO);
        params.put("APPROVE_BY", bdApproval.APPROVE_BY);
        params.put("APPROVE_DATE", bdApproval.APPROVE_DATE);

        if (bdApproval.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           // Map<String, Object> params1 = new HashMap<>();
            //bdApproval.APPROVAL_NO = db.queryForObject(" SELECT S_AC_BUDGETAPPROVAL.NEXTVAL  FROM DUAL ", params1, String.class);
            bdApproval.APPROVAL_NO = String.valueOf(keyDao.getPk("AC_BUDGETAPPROVAL"));
            params.put("APPROVAL_NO", bdApproval.APPROVAL_NO);
            sql.append("   INSERT INTO AC_BUDGETAPPROVAL (APPROVAL_NO,");
            sql.append("   EMP_NO,");
            sql.append("   APRV_FLAG,");
            sql.append("   DESCR,");
            sql.append("   BUDGET_NO,");
            sql.append("   STEP_NO,");
            sql.append("   APPROVE_DATE,");
            sql.append("   APPROVE_BY)");
            sql.append("   VALUES (:APPROVAL_NO,");
            sql.append("   :EMP_NO,");
            sql.append("   0,");
            sql.append("   NULL,");
            sql.append("   :BUDGET_NO,");
            sql.append("   2,");
            sql.append("   SYSDATE,");
            sql.append("   :EMP_NO)");

            db.update(sql.toString(), params);
            bdApproval.SQL_STATE = KEY.SQL_UPDATE;

        }
        return bdApproval;
    }

}
