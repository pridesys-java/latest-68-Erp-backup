/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

/**
 *
 * @author pridesys
 */
import com.pridesyserp.ac.dao.AC1046Dao;
import com.pridesyserp.ac.model.Budget;
import com.pridesyserp.ac.model.BudgetDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;

@Repository
public class AC1046DaoOrcl implements AC1046Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    public AC1046DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Budget saveBudget(Budget budget) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("BUDGET_NO", budget.BUDGET_NO);

        parms.put("ACC_NO", budget.ACC_NO);
        parms.put("BUDGET_PERIOD_NO", budget.BUDGET_PERIOD_NO);

        parms.put("REMARKS", budget.REMARKS);
        parms.put("BU_NO", budget.BU_NO);
        parms.put("APPROVE_FLAG", budget.APPROVE_FLAG);
        parms.put("APPROVE_BY", budget.APPROVE_BY);

        parms.put("COMMENTS_BU", budget.COMMENTS_BU);
        parms.put("COMMENTS_FIN_CHK", budget.COMMENTS_FIN_CHK);

        parms.put("COMMENTS_VERIFY", budget.COMMENTS_VERIFY);
        parms.put("COMMENTS_APPROVE ", budget.COMMENTS_APPROVE);

        parms.put("SS_CREATOR", budget.SS_CREATOR);
        parms.put("SS_CREATED_ON", budget.SS_CREATED_ON);
        parms.put("SS_MODIFIER", budget.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", budget.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", budget.SS_OG_NO);
        parms.put("COMPANY_NO", budget.COMPANY_NO);
        parms.put("SS_UPLOADED_ONBYTE", budget.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", budget.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", budget.SS_IS_UPLOADED);

        if (budget.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
           // Map<String, Object> params1 = new HashMap<>();
           // budget.BUDGET_NO = db.queryForObject(" SELECT S_AC_BUDGET.NEXTVAL  FROM DUAL ", params1, String.class);
            budget.BUDGET_NO = String.valueOf(keyDao.getPk("AC_BUDGET"));
            parms.put("BUDGET_NO", budget.BUDGET_NO);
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
            sql.append("   COMMENTS_BU,");
            sql.append("   COMMENTS_FIN_CHK,");
            sql.append("   COMMENTS_VERIFY,");
            sql.append("   COMMENTS_APPROVE )");
            sql.append("   VALUES ( :BUDGET_NO,");
            sql.append("   :ACC_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :BUDGET_PERIOD_NO,");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO,");
            sql.append("   :REMARKS,");
            sql.append("   :APPROVE_FLAG,");
            sql.append("   :APPROVE_BY,");
            sql.append("   :COMMENTS_BU,");
            sql.append("   :COMMENTS_FIN_CHK,");
            sql.append("   :COMMENTS_VERIFY,");
            sql.append("   :COMMENTS_APPROVE )");
            db.update(sql.toString(), parms);

            //   db.update(sql.toString(), parms);
        } else if (budget.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("     UPDATE AC_BUDGET SET ");
            sql.append("     ACC_NO = :ACC_NO,");
            sql.append("     SS_MODIFIER = :SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("     BUDGET_PERIOD_NO = :BUDGET_PERIOD_NO,");
            //sql.append("     SS_OG_NO = :SS_OG_NO,");
           // sql.append("     COMPANY_NO = :COMPANY_NO,");
            sql.append("     REMARKS = :REMARKS,");
            sql.append("     BU_NO = :BU_NO,");
            sql.append("     APPROVE_FLAG = :APPROVE_FLAG,");
            sql.append("     APPROVE_BY = :APPROVE_BY,");
            sql.append("     COMMENTS_BU = :COMMENTS_BU,");
            sql.append("     COMMENTS_FIN_CHK = :COMMENTS_FIN_CHK,");
            sql.append("     COMMENTS_VERIFY = :COMMENTS_VERIFY,");
            sql.append("     COMMENTS_APPROVE = :COMMENTS_APPROVE");
            sql.append("     WHERE BUDGET_NO = :BUDGET_NO");
            db.update(sql.toString(), parms);

        } else if (budget.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_BUDGET WHERE BUDGET_NO = :BUDGET_NO ");
            db.update(sql.toString(), parms);
        }

        // insert statement
        budget.SQL_STATE = KEY.SQL_UPDATE;
        return budget;
    }

    @Override
    public BudgetDtl saveBudgetDtl(BudgetDtl budgetDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("BUDGETDLT_NO", budgetDtl.BUDGETDLT_NO);
        parms.put("BUDGET_NO", budgetDtl.BUDGET_NO);

        parms.put("DRCV_AMT", budgetDtl.DRCV_AMT);
        parms.put("DESCR", budgetDtl.DESCR);
        parms.put("QUARTER_NO", budgetDtl.QUARTER_NO);
        parms.put("QTY", budgetDtl.QTY);
        parms.put("TITLE", budgetDtl.TITLE);
        parms.put("APPROVE_AMT ", budgetDtl.APPROVE_AMT);

        parms.put("SS_CREATOR", budgetDtl.SS_CREATOR);
        parms.put("SS_OG_NO", budgetDtl.SS_OG_NO);
        parms.put("COMPANY_NO", budgetDtl.COMPANY_NO);
        parms.put("SS_MODIFIER", budgetDtl.SS_MODIFIER);

        if (budgetDtl.SQL_STATE == KEY.SQL_INSERT) {
         //   Map<String, Object> params1 = new HashMap<>();
           // budgetDtl.BUDGETDLT_NO = db.queryForObject(" SELECT  S_AC_BUDGETDTL.NEXTVAL  FROM DUAL ", params1, String.class);
            budgetDtl.BUDGETDLT_NO = String.valueOf(keyDao.getPk("AC_BUDGETDTL"));
            parms.put("ACC_REF_NO", budgetDtl.BUDGETDLT_NO);
            sql.append("    INSERT INTO AC_BUDGETDTL (");
            sql.append("    BUDGETDLT_NO,");
            sql.append("    BUDGET_NO,");
            sql.append("    DRCV_AMT,");
            sql.append("    DESCR,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO,");
            sql.append("    QUARTER_NO,");
            sql.append("    QTY,");
            sql.append("    TITLE,");
            sql.append("    APPROVE_AMT )");
            sql.append("    VALUES ( :BUDGETDLT_NO,");
            sql.append("    :BUDGET_NO,");
            sql.append("    :DRCV_AMT,");
            sql.append("    :ESCR,");
            sql.append("    :SS_CREATOR,");
            sql.append("    TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO,");
            sql.append("    :QUARTER_NO,");
            sql.append("    :QTY,");
            sql.append("    :TITLE,");
            sql.append("    :APPROVE_AMT )");

            db.update(sql.toString(), parms);
            //  refCompany.SQL_STATE = KEY.SQL_UPDATE;

        } else if (budgetDtl.SQL_STATE == KEY.SQL_UPDATE) {
            sql.append("   UPDATE AC_BUDGETDTL SET ");
            sql.append("   DRCV_AMT = :DRCV_AMT,");
            sql.append("   DESCR = :DESCR,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
           // sql.append("   SS_OG_NO = :SS_OG_NO,");
          //  sql.append("   COMPANY_NO = :COMPANY_NO,");
            sql.append("   QUARTER_NO = :QUARTER_NO,");
            sql.append("   QTY = :QTY,");
            sql.append("   TITLE = :TITLE,");
            sql.append("   APPROVE_AMT = :APPROVE_AMT");
            sql.append("   WHERE BUDGETDLT_NO = :BUDGETDLT_NO");
            db.update(sql.toString(), parms);

        } else if (budgetDtl.SQL_STATE == KEY.SQL_DELETE) {
            sql.append(" DELETE FROM AC_BUDGETDTL WHERE BUDGETDLT_NO = :BUDGETDLT_NO");
            db.update(sql.toString(), parms);
        }
        budgetDtl.SQL_STATE = KEY.SQL_UPDATE;
        return budgetDtl;
    }
    
    @Override
    public void updateBudgetStatus(Long budgetNo, Long empNo, Long status, Long approvalStatus) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        Map<String, Object> params1 = new HashMap<>();
        if(approvalStatus==1) {
            sql = new StringBuilder();
            params = new HashMap<>();
            sql.append("   UPDATE AC_BUDGET");
            sql.append("   SET STATUS=:P_STATUS,");
            sql.append("    APPROVE_BY=:EMP_NO,");
            sql.append("    APPROVE_FLAG=1 ");
            sql.append("   WHERE BUDGET_NO =:BUDGET_NO");

            params.put("BUDGET_NO", budgetNo);
            params.put("P_STATUS", 6);
            params.put("EMP_NO", empNo);
            db.update(sql.toString(), params);

            sql = new StringBuilder();
            params = new HashMap<>();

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
            sql.append("   1,");
            sql.append("   NULL,");
            sql.append("   :BUDGET_NO,");
            sql.append("   6,");
            sql.append("   SYSDATE,");
            sql.append("   :EMP_NO)");
            params.put("BUDGET_NO", budgetNo);
            params.put("EMP_NO", empNo);
            params.put("STEP_NO", status);
            db.update(sql.toString(), params);
        } else {
            sql = new StringBuilder();
            params = new HashMap<>();
            sql.append("  delete from AC_BUDGETAPPROVAL where BUDGET_NO = :BUDGET_NO and STEP_NO = 6");
            
            params.put("BUDGET_NO", budgetNo);
            db.update(sql.toString(), params);
            sql = new StringBuilder();
            sql.append("   UPDATE AC_BUDGET");
            sql.append("   SET STATUS=5,");
            sql.append("    APPROVE_BY=null,");
            sql.append("    APPROVE_FLAG=null");
            sql.append("   WHERE BUDGET_NO =:BUDGET_NO");
            
            params = new HashMap<>();
            params.put("BUDGET_NO", budgetNo);
            db.update(sql.toString(), params);
        
        }
    }

}
