/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.*;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetApproval;
import com.pridesyserp.ac.model.BudgetDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;

import java.util.HashMap;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1045DaoOrcl implements AC1045Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
         @Lazy
    private KeyDao keyDao;
    @Autowired
    public AC1045DaoOrcl(NamedParameterJdbcTemplate _db) {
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
        params.put("BU_NAME", budget.BU_NAME);
        params.put("RCV_AMT", budget.RCV_AMT);
        params.put("REQ_AMT", budget.REQ_AMT);
        params.put("APPROVE_AMT", budget.APPROVE_AMT);
        params.put("APP_AMT", budget.APP_AMT);
        params.put("CONSUMED_AMT", budget.CONSUMED_AMT);
        params.put("PENDING_AMT", budget.PENDING_AMT);
        params.put("TRANSFER_AMT", budget.TRANSFER_AMT);
        params.put("BU_NAME_TR", budget.BU_NAME_TR);
        params.put("BU_NO_TR", budget.BU_NO_TR);
        params.put("ACC_NAME_TR", budget.ACC_NAME_TR);
        params.put("ACC_NO_TR", budget.ACC_NO_TR);
        params.put("ACC_NAME", budget.ACC_NAME);
        params.put("ACC_CODE", budget.ACC_CODE);
        params.put("ACC_NAME", budget.ACC_NAME);
        params.put("CHECK_FLAG", budget.CHECK_FLAG);
        params.put("STATUS_NAME", budget.STATUS_NAME);


        params.put("STATUS_BY", budget.STATUS_BY);
        params.put("CHECK", budget.CHECK);
        params.put("BUDGETTRANS_NO", budget.BUDGETTRANS_NO);
       // params.put("BU_NO_TR", budget.BU_NO_TR);

        
        
        params.put("APPROVE_FLAG", budget.APPROVE_FLAG);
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

        StringBuilder sql3 = new StringBuilder();
        sql3.append("   SELECT COUNT(*)  VALUE1 FROM AC_BUDGET");
        sql3.append("   WHERE ACC_NO=:ACC_NO AND BU_NO=:BU_NO AND BUDGET_PERIOD_NO=:BUDGET_PERIOD_NO ");
        Map<String, Object> parms3 = new HashMap<String, Object>();
        parms3.put("BU_NO", budget.BU_NO);
        parms3.put("BUDGET_PERIOD_NO", budget.BUDGET_PERIOD_NO);
        parms3.put("ACC_NO", budget.ACC_NO);

        Map result = db.queryForMap(sql3.toString(), parms3);
        parms3.putAll(result);
        budget.Valid = ParserUtils.getLong(result, "VALUE1").intValue();
        //Long b = headIdentity.Valid;

        if (budget.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           // Map<String, Object> params1 = new HashMap<>();
           // budget.BUDGET_NO = db.queryForObject(" SELECT S_AC_BUDGET.NEXTVAL  FROM DUAL ", params1, String.class);
            budget.BUDGET_NO = String.valueOf(keyDao.getPk("AC_BUDGET"));
            params.put("BUDGET_NO", budget.BUDGET_NO);
            if (budget.Valid.equals(0)) {
                sql.append("    INSERT INTO AC_BUDGET (");
                sql.append("    BUDGET_NO,");
                sql.append("    ACC_NO,");
                sql.append("    SS_CREATOR,");
                sql.append("   SS_CREATED_ON,");
                sql.append("    BUDGET_PERIOD_NO,");
                sql.append("    SS_OG_NO,");
                sql.append("    COMPANY_NO,");
                sql.append("    REMARKS,");
                sql.append("    BU_NO,");
                sql.append("    APPROVE_FLAG,");
                sql.append("    APPROVE_BY,");
                sql.append("    STATUS");
                sql.append("    )");
                sql.append("    VALUES (:BUDGET_NO,");
                sql.append("    :ACC_NO,");
                sql.append("    :SS_CREATOR,");
               sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("    :BUDGET_PERIOD_NO,");
                sql.append("    :SS_OG_NO,");
                sql.append("    :COMPANY_NO,");
                sql.append("    :REMARKS,");
                sql.append("    :BU_NO,");
                sql.append("    :APPROVE_FLAG,");
                sql.append("    :APPROVE_BY,");
                sql.append("    :STATUS)");

                db.update(sql.toString(), params);
                budget.SQL_STATE = KEY.SQL_UPDATE;
            } else {

                budget.SaveDtl = 0;

            }

        } else if (budget.SQL_STATE == KEY.SQL_UPDATE) {

            if (budget.Valid.equals(0)) {
                sql.append("   UPDATE AC_BUDGET SET ");
                sql.append("   ACC_NO = :ACC_NO,");
                sql.append("   SS_MODIFIER = :SS_MODIFIER,");
                sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("   BUDGET_PERIOD_NO = :BUDGET_PERIOD_NO,");
                sql.append("   SS_OG_NO = :SS_OG_NO,");
                sql.append("   COMPANY_NO = :COMPANY_NO,");
                sql.append("   REMARKS = :REMARKS,");
                sql.append("   BU_NO = :BU_NO,");
                sql.append("   APPROVE_FLAG = :APPROVE_FLAG,");
                sql.append("   APPROVE_BY = :APPROVE_BY,");
                sql.append("    COMMENTS_BU = :COMMENTS_BU,");
                sql.append("    COMMENTS_FIN_CHK = :COMMENTS_FIN_CHK,");
                sql.append("    COMMENTS_VERIFY = :COMMENTS_VERIFY,");
                sql.append("    COMMENTS_APPROVE = :COMMENTS_APPROVE,");
                sql.append("   STATUS = :STATUS");
                //1050

                sql.append("    WHERE BUDGET_NO = :BUDGET_NO");
                db.update(sql.toString(), params);
            } else if (budget.Valid > 0) {

                sql.append("   UPDATE AC_BUDGET SET ");
                // sql.append("   ACC_NO = :ACC_NO,");
                sql.append("   SS_MODIFIER = :SS_MODIFIER,");
               sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("   BUDGET_PERIOD_NO = :BUDGET_PERIOD_NO,");
                sql.append("   SS_OG_NO = :SS_OG_NO,");
                sql.append("   COMPANY_NO = :COMPANY_NO,");
                sql.append("   REMARKS = :REMARKS,");
                // sql.append("   BU_NO = :BU_NO,");
                sql.append("   APPROVE_FLAG = :APPROVE_FLAG,");
                sql.append("   APPROVE_BY = :APPROVE_BY,");
                sql.append("   STATUS = :STATUS,");
                //1050
                sql.append("    COMMENTS_BU = :COMMENTS_BU,");
                sql.append("    COMMENTS_FIN_CHK = :COMMENTS_FIN_CHK,");
                sql.append("    COMMENTS_VERIFY = :COMMENTS_VERIFY,");
                sql.append("    COMMENTS_APPROVE = :COMMENTS_APPROVE");

                sql.append("    WHERE BUDGET_NO = :BUDGET_NO");
                db.update(sql.toString(), params);

            }

        } else if (budget.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_BUDGET WHERE BUDGET_NO = :BUDGET_NO");
            db.update(sql.toString(), params);
        }

        budget.BUDGET_PERIOD = budget.BUDGET_NO;
        return budget;
    }

    @Override
    public BudgetDtl saveBudgetsDtl(BudgetDtl budgetDtl) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("BUDGETDLT_NO", budgetDtl.BUDGETDLT_NO);
        params.put("BUDGET_NO", budgetDtl.BUDGET_NO);
        params.put("RCV_AMT", budgetDtl.RCV_AMT);
        params.put("APPROVE_AMT", budgetDtl.APPROVE_AMT);
        params.put("QTY", budgetDtl.QTY);
        params.put("DESCR", budgetDtl.DESCR);
        params.put("TITLE", budgetDtl.TITLE);
        params.put("QUARTER_NO", budgetDtl.QUARTER_NO);
        params.put("SS_CREATOR", budgetDtl.SS_CREATOR);
        params.put("SS_OG_NO", budgetDtl.SS_OG_NO);
        params.put("SS_CREATOR", budgetDtl.SS_CREATOR);
        params.put("SS_OG_NO", budgetDtl.SS_OG_NO);
        params.put("SS_MODIFIER", budgetDtl.SS_MODIFIER);
        params.put("COMPANY_NO", budgetDtl.COMPANY_NO);

        if (budgetDtl.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
          //  Map<String, Object> params1 = new HashMap<>();
            //budgetDtl.BUDGETDLT_NO = db.queryForObject(" SELECT S_AC_BUDGETDTL.NEXTVAL FROM DUAL ", params1, String.class);
           budgetDtl.BUDGETDLT_NO = String.valueOf(keyDao.getPk("AC_BUDGETDTL"));
            
            params.put("BUDGETDLT_NO", budgetDtl.BUDGETDLT_NO);
            sql.append("    INSERT INTO AC_BUDGETDTL (");
            sql.append("    BUDGETDLT_NO,");
            sql.append("    BUDGET_NO,");
            sql.append("    RCV_AMT,");
            sql.append("    DESCR,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO,");
            sql.append("    QUARTER_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    QTY,");
            sql.append("    TITLE )");
            sql.append("    VALUES ( :BUDGETDLT_NO,");
            sql.append("    :BUDGET_NO,");
            sql.append("    :RCV_AMT,");
            sql.append("    :DESCR,");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :QUARTER_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :QTY,");
            sql.append("    :TITLE )");
            db.update(sql.toString(), params);
            budgetDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (budgetDtl.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_BUDGETDTL SET ");
            // sql.append("    BUDGET_NO = :BUDGET_NO,");
            sql.append("    RCV_AMT = :RCV_AMT,");
            sql.append("    APPROVE_AMT = :APPROVE_AMT,");
            sql.append("    DESCR = :DESCR,");
            sql.append("    SS_OG_NO = :SS_OG_NO,");
            sql.append("    COMPANY_NO = :COMPANY_NO,");
            sql.append("    QUARTER_NO = :QUARTER_NO,");
            sql.append("    QTY = :QTY,");
            sql.append("    SS_MODIFIER =:SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    TITLE = :TITLE");
            sql.append("    WHERE BUDGETDLT_NO = :BUDGETDLT_NO");
            db.update(sql.toString(), params);

        } else if (budgetDtl.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_BUDGETDTL WHERE BUDGETDLT_NO = :BUDGETDLT_NO");
            db.update(sql.toString(), params);
        }
        return budgetDtl;
    }
     @Override
     @Transactional
    public String budgetDelete(String budgetNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_BUDGETDTL WHERE BUDGET_NO=:BUDGET_NO");
        parms.put("BUDGET_NO", budgetNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_BUDGET  WHERE BUDGET_NO=:BUDGET_NO");
        parms.put("BUDGET_NO", budgetNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }

    @Override
    public void removeBudgetApproval(Long budgetNo, Long status) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   DELETE FROM AC_BUDGETAPPROVAL");
        sql.append("   WHERE BUDGET_NO = :P_BUDGET_NO ");
        sql.append("   AND STEP_NO = :STEP_NO");
        params.put("P_BUDGET_NO", budgetNo);
        params.put("STEP_NO", status);
        db.update(sql.toString(), params);
    }

    @Override
    public void updateBudgetStatus(Long budgetNo, Long status) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   UPDATE AC_BUDGET");
        sql.append("   SET STATUS=:P_STATUS");
        sql.append("   WHERE BUDGET_NO =:BUDGET_NO");

        params.put("BUDGET_NO", budgetNo);
        params.put("P_STATUS", status);
        db.update(sql.toString(), params);
    }

    @Override
    public void saveBudgetApproval(Long budgetNo, Long empNo, Long status) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("   INSERT INTO AC_BUDGETAPPROVAL (APPROVAL_NO,");
        sql.append("   EMP_NO,");
        sql.append("   APRV_FLAG,");
        sql.append("   DESCR,");
        sql.append("   BUDGET_NO,");
        sql.append("   STEP_NO,");
        sql.append("   APPROVE_DATE,");
        sql.append("   APPROVE_BY)");
        sql.append("   VALUES (S_AC_BUDGETAPPROVAL.NEXTVAL,");
        sql.append("   :EMP_NO,");
        sql.append("   0,");
        sql.append("   NULL,");
        sql.append("   :BUDGET_NO,");
        sql.append("   :STEP_NO,");
        sql.append("   SYSDATE,");
        sql.append("   :EMP_NO)");
        params.put("BUDGET_NO", budgetNo);
        params.put("EMP_NO", empNo);
        params.put("STEP_NO", status);
        db.update(sql.toString(), params);
        // bdApproval.SQL_STATE = KEY.SQL_UPDATE;

    }
    // return bdApproval;

    @Override
    public BudgetApproval savebudgetApprovals(BudgetApproval budApproval) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("EMP_NO", budApproval.EMP_NO);
        params.put("APRV_FLAG", budApproval.APRV_FLAG);
        params.put("DESCR", budApproval.DESCR);
        params.put("BUDGET_NO", budApproval.BUDGET_NO);
        params.put("STEP_NO", budApproval.STEP_NO);
        params.put("APPROVE_DATE", budApproval.APPROVE_DATE);
        params.put("APPROVE_BY", budApproval.APPROVE_BY);

        if (budApproval.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           // Map<String, Object> params1 = new HashMap<>();
           // budApproval.APPROVAL_NO = db.queryForObject(" SELECT S_AC_BUDGETAPPROVAL.NEXTVAL  FROM DUAL ", params1, String.class);
           budApproval.APPROVAL_NO = String.valueOf(keyDao.getPk("AC_BUDGETAPPROVAL"));
            params.put("APPROVAL_NO", budApproval.APPROVAL_NO);
            sql.append("   INSERT INTO AC_BUDGETAPPROVAL (APPROVAL_NO,");
            sql.append("   EMP_NO,");
            sql.append("   APRV_FLAG,");
            sql.append("   DESCR,");
            sql.append("   BUDGET_NO,");
            sql.append("   STEP_NO,");
            sql.append("   APPROVE_DATE,");
            sql.append("   APPROVE_BY)");
            sql.append("   VALUES (S_AC_BUDGETAPPROVAL.NEXTVAL,");
            sql.append("   :EMP_NO,");
            sql.append("   0,");
            sql.append("   NULL,");
            sql.append("   :BUDGET_NO,");
            sql.append("   :STEP_NO,");
            sql.append("   SYSDATE,");
            sql.append("   :EMP_NO)");

            db.update(sql.toString(), params);
            budApproval.SQL_STATE = KEY.SQL_UPDATE;

        } else {

        }
        return budApproval;

    }
}
