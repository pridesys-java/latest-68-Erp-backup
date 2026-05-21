/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1005Dao;
import com.pridesyserp.ac.model.Period;
import com.pridesyserp.ac.model.GroupPeriod;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Date;
import java.sql.Types;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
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
//import org.springframework.transaction.annotation.Transactional;

@Repository
public class AC1005DaoOrcl implements AC1005Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;
    
    @Autowired
      @Lazy
    private KeyDao keyDao;

    @Autowired
    public AC1005DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

  

  
    @Override
    public Period savePeriod(Period period) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("PERIOD_NO", period.PERIOD_NO);
        parms.put("START_PERIOD_DATE", period.START_PERIOD_DATE);
        parms.put("START_PERIOD_DATE", period.START_PERIOD_DATE);
        parms.put("END_PERIOD_DATE", period.END_PERIOD_DATE);
        parms.put("SS_CREATOR", period.SS_CREATOR);
        parms.put("SS_CREATED_ON", period.SS_CREATED_ON);
        parms.put("SS_MODIFIER", period.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", period.SS_MODIFIED_ON);
        parms.put("CLOSE_FLAG", period.CLOSE_FLAG);
        parms.put("SS_OG_NO", period.SS_OG_NO);
        parms.put("COMPANY_NO", period.COMPANY_NO);
        parms.put("SS_UPLOADED_ON", period.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", period.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", period.SS_IS_UPLOADED);

        if (period.SQL_STATE == KEY.SQL_INSERT) {

            sql = new StringBuilder();
            
           period.PERIOD_NO = String.valueOf(keyDao.getPk("AC_PERIOD"));
           parms.put("PERIOD_NO", period.PERIOD_NO);
            sql.append("INSERT INTO AC_PERIOD (PERIOD_NO");
            sql.append(", START_PERIOD_DATE");
            sql.append(", END_PERIOD_DATE");
            sql.append(", CLOSE_FLAG");
            sql.append(", SS_CREATOR");
            sql.append(", SS_OG_NO");
            sql.append(", COMPANY_NO)");
            sql.append("VALUES (:PERIOD_NO");
            sql.append(", :START_PERIOD_DATE");
            sql.append(", :END_PERIOD_DATE");
            sql.append(", :CLOSE_FLAG");
            sql.append(", :SS_CREATOR");
            sql.append(", :SS_OG_NO");
            sql.append(", :COMPANY_NO)");

            db.update(sql.toString(), parms);
        } //   parms = new HashMap<>();
        else if (period.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append(" UPDATE AC_PERIOD");
            sql.append("  SET ");
            sql.append("  START_PERIOD_DATE = :START_PERIOD_DATE,");
            sql.append("  END_PERIOD_DATE = :END_PERIOD_DATE,");
            sql.append("  CLOSE_FLAG = :CLOSE_FLAG,");
            sql.append("  SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_OG_NO = :SS_OG_NO,");
            sql.append("  COMPANY_NO = :COMPANY_NO,");
            sql.append("  WHERE PERIOD_NO = :PERIOD_NO");
            db.update(sql.toString(), parms);

        } else if (period.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_PERIOD WHERE PERIOD_NO=:PERIOD_NO");
            db.update(sql.toString(), parms);
        }

        return period;
    }

    @Override
    public GroupPeriod saveGroupPeriod(GroupPeriod gPeriod) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("GROUPPERIOD_NO", gPeriod.GROUPPERIOD_NO);
        parms.put("START_PERIOD_DATE", gPeriod.START_PERIOD_DATE);
        parms.put("END_PERIOD_DATE", gPeriod.END_PERIOD_DATE);
        parms.put("PERIOD_RANGE", gPeriod.PERIOD_RANGE);
        
        parms.put("SS_CREATOR", gPeriod.SS_CREATOR);
        parms.put("SS_CREATED_ON", gPeriod.SS_CREATED_ON);
        parms.put("SS_MODIFIER", gPeriod.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", gPeriod.SS_MODIFIED_ON);
        parms.put("SS_OG_NO", gPeriod.SS_OG_NO);

        parms.put("COMPANY_NO", gPeriod.COMPANY_NO);

        if (gPeriod.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            //Map<String, Object> params1 = new HashMap<>();
            //gPeriod.GROUPPERIOD_NO = db.queryForObject(" SELECT S_AC_GROUPPERIOD.NEXTVAL  FROM DUAL ", params1, String.class);
            gPeriod.GROUPPERIOD_NO = String.valueOf(keyDao.getPk("AC_GROUPPERIOD"));
            parms.put("GROUPPERIOD_NO", gPeriod.GROUPPERIOD_NO);
            sql.append("   INSERT INTO AC_GROUPPERIOD (GROUPPERIOD_NO,");
            sql.append("   START_PERIOD_DATE,");
            sql.append("   END_PERIOD_DATE,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:GROUPPERIOD_NO,");
            sql.append("   :START_PERIOD_DATE,");
            sql.append("   :END_PERIOD_DATE,");
            sql.append("   :SS_CREATOR,");
              sql.append(" TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), parms);
            gPeriod.SQL_STATE = KEY.SQL_UPDATE;
        } //   parms = new HashMap<>();
        else if (gPeriod.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append(" UPDATE AC_GROUPPERIOD");
            //sql.append(" SET GROUPPERIOD_NO = : GROUPPERIOD_NO,");
            sql.append(" START_PERIOD_DATE = :START_PERIOD_DATE,");
            sql.append(" END_PERIOD_DATE = :END_PERIOD_DATE,");
         sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append(" SS_OG_NO = :SS_OG_NO");
           
            sql.append(" WHERE GROUPPERIOD_NO = :GROUPPERIOD_NO");

            db.update(sql.toString(), parms);

        } else if (gPeriod.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_GROUPPERIOD WHERE GROUPPERIOD_NO=:GROUPPERIOD_NO");
            db.update(sql.toString(), parms);
        }

        return gPeriod;
    }

   

    @Override
    @Transactional
    public Map saveOpeningPeriods(Map<String, Object> openPeriods, Long USER_NO, Long COMPANY_NO) {
        List openingPeriods = (List<Map<String, Object>>) openPeriods.get("openPeriods");
        Map<String, Object> params;
        StringBuilder sql;
        for (Iterator it = openingPeriods.iterator(); it.hasNext();) {
            sql = new StringBuilder();
            Map<String, Object> object = (Map<String, Object>) it.next();
            params = ParserUtils.mapCheckedNull(object);
            if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_INSERT) {
                sql.append("INSERT INTO AC_OPENPERIOD (OPENPERIOD_NO,");
                sql.append("PERIOD_NO,");
                sql.append("GROUPPERIOD_NO,");
                sql.append("ACC_NO,");
                sql.append("OPEN_DATE,");
                sql.append("DR,");
                sql.append("CR,");
                sql.append("COST_NO,");
                sql.append("BA_NO,");
                sql.append("CURRENCY_NO,");
                sql.append("EXCHANGE_RATE,");
                sql.append("DR_FC,");
                 sql.append("CR_FC,");
                sql.append("SS_CREATOR,");
                sql.append(" SS_CREATED_ON,");
                sql.append("SS_OG_NO,");
                sql.append("COMPANY_NO)");
                sql.append("VALUES (S_AC_OPENPERIOD.NEXTVAL,");
                sql.append(":PERIOD_NO,");
                sql.append(":GROUPPERIOD_NO,");
                sql.append(":ACC_NO,");
                sql.append(":OPEN_DATE,");
                sql.append(":DR,");
                sql.append(":CR,");
                sql.append(":COST_NO,");
                sql.append(":BA_NO,");
                 sql.append(":CURRENCY_NO,");
                sql.append(":EXCHANGE_RATE,");
                sql.append(":DR_FC,");
                 sql.append(":CR_FC,");
               sql.append("   :SS_CREATOR,");
              sql.append(" TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append(":SS_OG_NO,");
                sql.append(":COMPANY_NO)");

                params.put("OPEN_DATE", ParserUtils.getDate(params, "OPEN_DATE"));
                params.put("SS_CREATOR", USER_NO);
                params.put("SS_OG_NO", COMPANY_NO);
                params.put("COMPANY_NO", COMPANY_NO);
                db.update(sql.toString(), params);
            } else if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_UPDATE) {
                sql.append("  UPDATE AC_OPENPERIOD");
                sql.append("  SET ");
                sql.append("  ACC_NO = :ACC_NO,");
                sql.append("  OPEN_DATE = :OPEN_DATE,");
                sql.append("  DR = :DR,");
                sql.append("  CR = :CR,");
                sql.append("  COST_NO = :COST_NO,");
                sql.append("  BA_NO = :BA_NO,");
                sql.append("CURRENCY_NO=:CURRENCY_NO,");
                sql.append("EXCHANGE_RATE=:EXCHANGE_RATE,");
                sql.append("DR_FC=:DR_FC,");
                sql.append("CR_FC=:CR_FC,");
                sql.append("   SS_MODIFIER = :SS_MODIFIER,");
                sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
                sql.append("  SS_OG_NO = :SS_OG_NO,");
                sql.append("  COMPANY_NO = :COMPANY_NO");
                sql.append("  WHERE OPENPERIOD_NO = :OPENPERIOD_NO");

                params.put("OPEN_DATE", ParserUtils.getDate(params, "OPEN_DATE"));
                params.put("SS_MODIFIER", USER_NO);
                params.put("SS_OG_NO", COMPANY_NO);
                params.put("COMPANY_NO", COMPANY_NO);
                params.put("OPENPERIOD_NO", ParserUtils.getString(params, "OPENPERIOD_NO"));
                db.update(sql.toString(), params);
            } else if (ParserUtils.getLong(params, "SQL_STATE") == KEY.SQL_DELETE) {
                sql.append(" DELETE FROM AC_OPENPERIOD WHERE OPENPERIOD_NO=:OPENPERIOD_NO");
                params.put("OPENPERIOD_NO", ParserUtils.getString(params, "OPENPERIOD_NO"));
                db.update(sql.toString(), params);
            }
            //  params.put("OPEN_DATE", ParserUtils.getDate(params, "OPEN_DATE"));
            //  params.put("OPENPERIOD_NO", ParserUtils.getString(params, "OPENPERIOD_NO"));
            //  params.put("ACC_NO", ParserUtils.getString(params, "ACC_NO"));
            //  params.put("PERIOD_NO", ParserUtils.getString(params, "PERIOD_NO"));
            //  params.put("DR", ParserUtils.getString(params, "DR"));
            //  params.put("CR", ParserUtils.getString(params, "CR"));
            //   params.put("COST_NO", ParserUtils.getString(params, "COST_NO"));
            //  params.put("BA_NO", ParserUtils.getString(params, "BA_NO"));
        }
        return openPeriods;
    }

    @Override
    @Transactional
    public String removePeriod(String periodNo) {
       StringBuilder sql = new StringBuilder();
         Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_OPENPERIOD  WHERE GROUPPERIOD_NO=:PERIOD_NO");
         parms.put("PERIOD_NO", periodNo);
         db.update(sql.toString(), parms);

         sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_PERIOD  WHERE GROUPPERIOD_NO=:PERIOD_NO");
         parms.put("PERIOD_NO", periodNo);
         db.update(sql.toString(), parms);
         
         sql = new StringBuilder();
        sql.append(" DELETE FROM  AC_GROUPPERIOD  WHERE GROUPPERIOD_NO=:PERIOD_NO");
         parms.put("PERIOD_NO", periodNo);
         db.update(sql.toString(), parms);
        return "";
    }

    @Override
    public void processPeriod(Long periodno, Date startDate, Date endDate, Long empNo, Long companyNo, Long opnPeriod, Long maxPeriod) {

        SimpleJdbcCall call_1 = new SimpleJdbcCall(dbTemplate).withCatalogName("K_SA").withProcedureName("P_SET_REPORT_CONTEXT");
        SqlParameterSource in_1 = new MapSqlParameterSource()
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT);
        call_1.execute(in_1);

        //Oracle back end procedure   01;
        SimpleJdbcCall accountclose = new SimpleJdbcCall(dbTemplate).withCatalogName("k_accounts").withProcedureName("p_accountclose");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("p_clsperiod", periodno, Types.BIGINT)
                .addValue("p_startdate", startDate, Types.DATE)
                .addValue("p_enddate", endDate, Types.DATE)
                .addValue("emp_no", empNo, Types.BIGINT)
                .addValue("p_og_no", companyNo, Types.BIGINT)
                .addValue("p_opn_period", null, Types.BIGINT);
        // accountclose.execute(in);
        Map<String, Object> params = accountclose.execute(in);
        //Oracle back end procedure   02;             

//              Long mm = ParserUtils.getLong(params, "V_OPN_PERIOD"); 
//              
//              if (max_period == null) {
//
//            max_period = ParserUtils.getLong(params, "V_OPN_PERIOD");
//
//                                     }
        SimpleJdbcCall closSales = new SimpleJdbcCall(dbTemplate).withCatalogName("k_sales").withProcedureName("p_close_Sales");
        SqlParameterSource csin = new MapSqlParameterSource()
                .addValue("p_cls_period", periodno, Types.BIGINT)
                .addValue("p_st_date", startDate, Types.DATE)
                .addValue("p_end_date", endDate, Types.DATE)
                .addValue("p_creator", empNo, Types.BIGINT)
                .addValue("p_og_no", companyNo, Types.BIGINT)
                .addValue("p_opn_period", ParserUtils.getLong(params, "V_OPN_PERIOD"), Types.BIGINT);
        // .addValue("p_opn_period", max_period, Types.BIGINT);

        closSales.execute(csin);

        //Oracle back end procedure   03;      
        SimpleJdbcCall closeeriod = new SimpleJdbcCall(dbTemplate).withCatalogName("k_purchase").withProcedureName("p_purchase_close_period");
        SqlParameterSource cpin = new MapSqlParameterSource()
                .addValue("p_cls_period", periodno, Types.BIGINT)
                //.addValue("v_opn_period", opn_period, Types.BIGINT)
                .addValue("p_st_date", endDate, Types.DATE)
                .addValue("p_creator", empNo, Types.BIGINT)
                .addValue("p_og_no", companyNo, Types.BIGINT)
                .addValue("p_opn_period", ParserUtils.getLong(params, "V_OPN_PERIOD"), Types.BIGINT);
        //.addValue("p_opn_period", max_period, Types.BIGINT);

        closeeriod.execute(cpin);
    }

    @Override
     @Transactional
    public Map getPeriodClose(Long PERIOD_NO) {

        SimpleJdbcCall gpriod = new SimpleJdbcCall(dbTemplate).withProcedureName("P_PERIOD_CHK");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_NO", PERIOD_NO, Types.BIGINT)
                .addValue("P_CLOSE_FLAG", null, Types.BIGINT)
                .addValue("P_MAX_PRO", null, Types.BIGINT)
                .addValue("P_MIN_PERIOD_NO", null, Types.BIGINT)
                .addValue("P_MIN_START_PERIOD_DATE ", null, Types.DATE)
                .addValue("P_MIN_END_PERIOD_DATE", null, Types.DATE)
                .addValue("P_MAX_CLOSE_FLAG", null, Types.BIGINT)
                .addValue("P_MAX_PERIOD_NO", null, Types.BIGINT)
                .addValue("P_MAXGROUP_NO", null, Types.BIGINT);
        Map<String, Object> result = gpriod.execute(in);
        return result;
    }

    @Override
    public void periodClose(String periodNo, Long maxPro) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("p_period_open");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_PERIOD_NO", periodNo, Types.BIGINT)
                .addValue("P_MAX_PRO", maxPro, Types.BIGINT);

        call.execute(in);


    }
}
