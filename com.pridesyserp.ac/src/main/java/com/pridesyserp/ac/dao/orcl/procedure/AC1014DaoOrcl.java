/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1014Dao;
import com.pridesyserp.ac.model.BankReconciliation;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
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
 * @author pridesys
 */
@Repository
public class AC1014DaoOrcl implements AC1014Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    @Lazy
    private KeyDao keyDao;
    @Autowired
    private JdbcTemplate dbTemplate;
    @Autowired
    AuthService auth;
    
    @Autowired
    public AC1014DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

   


    @Override
    public BankReconciliation updateBank(BankReconciliation bank) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("VDTL_NO", bank.VDTL_NO);
        params.put("BANK_DATE", bank.BANK_DATE);
        params.put("DESCR", bank.DESCR);
        
        params.put("BALANCE", bank.BALANCE);
        params.put("BALANCE_ENTER", bank.BALANCE_ENTER);
        params.put("CHEQUE_DATE", bank.CHEQUE_DATE);        
         params.put("CHEQUE_NO", bank.CHEQUE_NO);
        params.put("CR", bank.CR);
        params.put("DR", bank.DR);
        
         params.put("NARRATION", bank.NARRATION);
        params.put("V_DATE", bank.V_DATE);
        params.put("V_ID", bank.V_ID);
        params.put("V_NO", bank.V_NO);
        
        params.put("SS_CREATOR", bank.SS_CREATOR);
        params.put("SS_CREATED_ON", KEY.SYSDATE);
        params.put("SS_OG_NO", bank.SS_OG_NO);
        params.put("SS_MODIFIER", bank.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", bank.SS_MODIFIED_ON);
        params.put("BANK_DATE", ParserUtils.getDate(params, "BANK_DATE"));

        StringBuilder sql3 = new StringBuilder();
        sql3.append(" SELECT COUNT(*) VALUE1 FROM AC_BANKRECONCILIATION");
        sql3.append(" WHERE VDTL_NO=:P_VDTL_NO");
        //   sql3.append(" GROUP BY BANK_DATE");
        Map<String, Object> parms3 = new HashMap<String, Object>();
        parms3.put("P_VDTL_NO", bank.VDTL_NO);
        Map result = db.queryForMap(sql3.toString(), parms3);
        parms3.putAll(result);
        bank.VALID = ParserUtils.getLong(result, "VALUE1").intValue();

        if (bank.VALID > (0)) {
            sql3 = new StringBuilder();
            sql3.append(" SELECT  BANK_DATE FROM AC_BANKRECONCILIATION");
            sql3.append(" WHERE VDTL_NO=:P_VDTL_NO");
            //   sql3.append(" GROUP BY BANK_DATE");
            parms3 = new HashMap<String, Object>();
            parms3.put("P_VDTL_NO", bank.VDTL_NO);
            result = db.queryForMap(sql3.toString(), parms3);
            parms3.putAll(result);

        }

        bank.VALID_BANK_DATE = ParserUtils.getString(result, "BANK_DATE").toString();

        if (bank.SQL_STATE == KEY.SQL_INSERT) {

          //  Map<String, Object> params1 = new HashMap<>();
           // bank.PK_NO = db.queryForObject(" SELECT S_AC_BANKRECONCILIATION.NEXTVAL  FROM DUAL ", params1, String.class);
          
            bank.PK_NO = String.valueOf(keyDao.getPk("AC_BANKRECONCILIATION"));
            params.put("PK_NO", bank.PK_NO);
            //params = ParserUtils.mapCheckedNull(params);

            sql.append("  INSERT INTO AC_BANKRECONCILIATION (");
            sql.append("   PK_NO,");
            sql.append("   VDTL_NO,");
            sql.append("   BANK_DATE,");
            sql.append("   DESCR,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO )");
            sql.append("   VALUES ( :PK_NO,");
            sql.append("   :VDTL_NO,");
            sql.append("   :BANK_DATE,");
            sql.append("   :DESCR,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO)");

            db.update(sql.toString(), params);
            bank.SQL_STATE = KEY.SQL_UPDATE;
            //return bank;
        } else if (bank.SQL_STATE == KEY.SQL_UPDATE) {

            if (bank.VALID.equals(0)) {

               // Map<String, Object> params1 = new HashMap<>();
              //  bank.PK_NO = db.queryForObject(" SELECT S_AC_BANKRECONCILIATION.NEXTVAL  FROM DUAL ", params1, String.class);
                bank.PK_NO = String.valueOf(keyDao.getPk("AC_BANKRECONCILIATION"));
                params.put("PK_NO", bank.PK_NO);
                //params = ParserUtils.mapCheckedNull(params);

                sql.append("  INSERT INTO AC_BANKRECONCILIATION (");
                sql.append("   PK_NO,");
                sql.append("   VDTL_NO,");
                sql.append("   BANK_DATE,");
                sql.append("   DESCR,");
                sql.append("   SS_CREATOR,");
                sql.append("   SS_CREATED_ON,");
                sql.append("   SS_OG_NO )");
                sql.append("   VALUES ( :PK_NO,");
                sql.append("   :VDTL_NO,");
                sql.append("   :BANK_DATE,");
                sql.append("   :DESCR,");
                sql.append("   :SS_CREATOR,");
                sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("   :SS_OG_NO)");

                db.update(sql.toString(), params);
                bank.SQL_STATE = KEY.SQL_UPDATE;
            } else if (bank.VALID_BANK_DATE == "null" && bank.VALID > 0) {
                bank.SQL_STATE = KEY.SQL_DELETE;
                sql.append(" DELETE FROM AC_BANKRECONCILIATION");
                sql.append(" WHERE VDTL_NO = :VDTL_NO");
                // params.put("P_VDTL_NO", bank.VDTL_NO);

                db.update(sql.toString(), params);

            } //else if ((bank.VALID>0 ) && (bank.VALID_BANK_DATE!= null)) 
            else if (bank.VALID_BANK_DATE != null && bank.VALID > 0) {

                sql.append("  UPDATE  AC_BANKRECONCILIATION SET");
                sql.append("   BANK_DATE = :BANK_DATE,");
                sql.append("  DESCR = :DESCR,");
                sql.append("  SS_MODIFIER = :SS_MODIFIER,");
               sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
                sql.append("  WHERE VDTL_NO = :VDTL_NO");
                db.update(sql.toString(), params);
            }

            // return bank;
        }

        return bank;
    }

    @Override
    @Transactional
    public Map bankReconciled(String recType, Long bankNo, Date stDate, Date endDate) {
//p_bank_output_bal
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_AC1014_BANK_OUTPUT_BAL");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_REC_TYPE", recType, Types.VARCHAR)
                .addValue("P_BK_NO", bankNo, Types.BIGINT)
                .addValue("P_ST_DATE", stDate, Types.DATE)
                .addValue("P_END_DATE", endDate, Types.DATE)
                .addValue("P_BK_SUMDR", null, Types.VARCHAR)
                .addValue("P_BK_SUMCR", null, Types.VARCHAR)
                .addValue("P_BA_SUMDR", null, Types.VARCHAR)
                .addValue("P_BA_SUMCR", null, Types.VARCHAR)
                .addValue("P_DR_DIFF", null, Types.VARCHAR)
                .addValue("P_CR_DIFF", null, Types.VARCHAR)
                .addValue("P_SUM_BAL", null, Types.VARCHAR)
                .addValue("P_BK_BAL", null, Types.VARCHAR)
                .addValue("P_BK_NOT_BAL", null, Types.VARCHAR);
        Map<String, Object> result = call.execute(in);
        return result;
    }
    
    
     @Override
    @Transactional
    public Map procBalanceQuery( Date stDate, Date endDate, Long accNo) {
//p_bank_output_bal
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_AC1014_BALANCE_QUERY");
        SqlParameterSource in = new MapSqlParameterSource()         
                .addValue("P_ST_DATE", stDate, Types.DATE)
                .addValue("P_END_DATE", endDate, Types.DATE)               
                .addValue("P_ACC_NO", accNo, Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT);
        Map<String, Object> result = call.execute(in);
        return result;
    }

}
