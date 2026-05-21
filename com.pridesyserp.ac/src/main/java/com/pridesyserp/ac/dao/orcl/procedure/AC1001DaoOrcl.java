/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.*;
import com.pridesyserp.ac.model.Chart;
import com.pridesyserp.ac.model.ChartCostCenter;
import com.pridesyserp.ac.model.ChartCompany;
import com.pridesyserp.ac.model.ChartBA;
import com.pridesyserp.ac.model.CostAllocationSetup;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.utils.ParserUtils;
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
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Jubayer
 */
@Repository
public class AC1001DaoOrcl implements AC1001Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;
    


    @Autowired
    public AC1001DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

   

    @Override
    public Chart saveChart(Chart chart) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("ACC_NO", chart.ACC_NO);
        parms.put("ACC_CODE", chart.ACC_CODE);
        parms.put("ACC_NAME", chart.ACC_NAME);
        parms.put("OLD_ACC_CODE", chart.OLD_ACC_CODE);
        parms.put("DESCR", chart.DESCR);
        parms.put("ACTIVE", chart.ACTIVE);
        parms.put("PARENT_ACC_NO", chart.PARENT_ACC_NO);
        parms.put("NATURE_NO", chart.NATURE_NO);
        parms.put("NATURE_CODE", chart.NATURE_CODE);
        parms.put("NATURE_NAME", chart.NATURE_NAME);

        parms.put("ORDER_SL", chart.ORDER_SL);
        parms.put("COST_FLG", chart.COST_FLG);
        parms.put("BA_FLG", chart.BA_FLG);
        parms.put("RECURRING_FLAG", chart.RECURRING_FLAG);
        parms.put("COST_SEL_TYPE", chart.COST_SEL_TYPE);
        parms.put("LVL", chart.LVL);
        parms.put("POST_FLG", chart.POST_FLG);
        parms.put("DEFAULT_CUR_NO", chart.DEFAULT_CUR_NO);

        parms.put("ALLOCATION_ACTIVE", chart.ALLOCATION_ACTIVE);
        parms.put("BA_SEL_TYPE", chart.BA_SEL_TYPE);
        parms.put("REF_ACC_NO", chart.REF_ACC_NO);
        parms.put("BU_NO", chart.BU_NO);        
        parms.put("SUMMARY_REPORT_LVL", chart.SUMMARY_REPORT_LVL);
        parms.put("PARENT_NAME", chart.PARENT_NAME);
        parms.put("PS_NODE_ID", chart.PS_NODE_ID);
        parms.put("SS_CREATOR", chart.SS_CREATOR);
        parms.put("SS_CREATED_ON", chart.SS_CREATED_ON);
        parms.put("SS_MODIFIER", chart.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", chart.SS_MODIFIED_ON);
        parms.put("COMPANY_NO", chart.COMPANY_NO);
        parms.put("SS_UPLOADED_ONBYTE", chart.SS_UPLOADED_ON);
        parms.put("SS_IS_DELETED", chart.SS_IS_DELETED);
        parms.put("SS_IS_UPLOADED", chart.SS_IS_UPLOADED);
        parms.put("SS_OG_NO", chart.SS_OG_NO);
        parms.put("REF_FLG", chart.REF_FLG);
        parms.put("REF_SEL_TYPE", chart.REF_SEL_TYPE);

        if (chart.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
           

            if (chart.PARENT_ACC_NO == null) {

                chart.LVL = 1;
            } else {

                StringBuilder sql3 = new StringBuilder();
                sql3.append("   SELECT          		LEVEL + 1 LVL");
                sql3.append("   FROM            			AC_CHART");
                sql3.append("   WHERE           		ACC_NO = :P_ACC");
                sql3.append("   START WITH      		PARENT_ACC_NO IS NULL");
                sql3.append("   CONNECT BY PRIOR	ACC_NO = PARENT_ACC_NO");
                Map<String, Object> parms3 = new HashMap<String, Object>();
                parms3.put("P_ACC", chart.PARENT_ACC_NO);
                Map result = db.queryForMap(sql3.toString(), parms3);
                parms3.putAll(result);
                chart.LVL = ParserUtils.getLong(result, "LVL").intValue();

            }

            parms.put("LVL", chart.LVL);
            
             Map<String, Object> params1 = new HashMap<>();
             chart.ACC_NO = db.queryForObject(" SELECT S_AC_CHART.NEXTVAL  FROM DUAL ", params1, String.class);
            
         //   chart.ACC_NO = String.valueOf(keyDao.getPk("AC_CHART"));
            parms.put("ACC_NO", chart.ACC_NO);
            sql.append("   INSERT INTO AC_CHART (ACC_NO,");
            sql.append("   ACC_CODE,");
            sql.append("   ACC_NAME,");
            sql.append("   OLD_ACC_CODE,");
            sql.append("   DESCR,");
            sql.append("   ACTIVE,");
            sql.append("   PARENT_ACC_NO,");
            sql.append("   NATURE_NO,");
            sql.append("   ORDER_SL,");
            sql.append("   COST_FLG,");
            sql.append("   BA_FLG,");
            sql.append("   RECURRING_FLAG,");
            sql.append("   COST_SEL_TYPE,");
            sql.append("   LVL,");
            sql.append("   SUMMARY_REPORT_LVL,");
            sql.append("   POST_FLG,");
            sql.append("   DEFAULT_CUR_NO,");
            sql.append("   ALLOCATION_ACTIVE,");
            sql.append("   BA_SEL_TYPE,");
            sql.append("   REF_ACC_NO,");
            sql.append("   BU_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   COMPANY_NO,");
            sql.append("   SS_OG_NO,");
            sql.append("   REF_FLG,");
            sql.append("   REF_SEL_TYPE)");
            
            sql.append("   VALUES (:ACC_NO,");
            sql.append("   :ACC_CODE,");
            sql.append("   :ACC_NAME,");
            sql.append("   :OLD_ACC_CODE,");
            sql.append("   :DESCR,");
            sql.append("   :ACTIVE,");
            sql.append("   :PARENT_ACC_NO,");
            sql.append("   :NATURE_NO,");
            sql.append("   :ORDER_SL,");
            sql.append("   :COST_FLG,");
            sql.append("   :BA_FLG,");
            sql.append("   :RECURRING_FLAG,");
            sql.append("   :COST_SEL_TYPE,");
            sql.append("   :LVL,");
            sql.append("   :SUMMARY_REPORT_LVL,");
            sql.append("   :POST_FLG,");
            sql.append("   :DEFAULT_CUR_NO,");
            sql.append("   :ALLOCATION_ACTIVE,");
            sql.append("   :BA_SEL_TYPE,");
            sql.append("   :REF_ACC_NO,");
            sql.append("   :BU_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :COMPANY_NO,");
            sql.append("   :SS_OG_NO,");
            sql.append("   :REF_FLG,");
            sql.append("   :REF_SEL_TYPE)");

            
            db.update(sql.toString(), parms);
            chart.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chart.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE AC_CHART");
            sql.append("   SET ACC_CODE = :ACC_CODE,");
            sql.append("   ACC_NAME = :ACC_NAME,");
            sql.append("   OLD_ACC_CODE = :OLD_ACC_CODE,");
            sql.append("   DESCR = :DESCR,");
            sql.append("   ACTIVE = :ACTIVE,");
            sql.append("   PARENT_ACC_NO = :PARENT_ACC_NO,");
            sql.append("   NATURE_NO = :NATURE_NO,");
            sql.append("   ORDER_SL = :ORDER_SL,");
            sql.append("   COST_FLG = :COST_FLG,");
            sql.append("   BA_FLG = :BA_FLG,");
            sql.append("   RECURRING_FLAG = :RECURRING_FLAG,");
            sql.append("   COST_SEL_TYPE = :COST_SEL_TYPE,");
            sql.append("   LVL = :LVL,");
            sql.append("   SUMMARY_REPORT_LVL = :SUMMARY_REPORT_LVL,");
            sql.append("   POST_FLG = :POST_FLG,");
            sql.append("   DEFAULT_CUR_NO = :DEFAULT_CUR_NO,");
            sql.append("   ALLOCATION_ACTIVE = :ALLOCATION_ACTIVE,");
            sql.append("   BA_SEL_TYPE = :BA_SEL_TYPE,");
            sql.append("   REF_ACC_NO = :REF_ACC_NO,");
            sql.append("   BU_NO = :BU_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("   SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   REF_FLG = :REF_FLG,");
            sql.append("   REF_SEL_TYPE = :REF_SEL_TYPE");
        
            
            sql.append("   WHERE ACC_NO = :ACC_NO");
            db.update(sql.toString(), parms);

        } else if (chart.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM AC_CHART   WHERE ACC_NO=:ACC_NO");
            db.update(sql.toString(), parms);
        }

        //db.update(sql.toString(), parms);
        // chart.SQL_STATE = KEY.SQL_UPDATE;
        // insert statement
        chart.CHART_ACC_NO = chart.ACC_NO;
        return chart;
    }

    @Override
    @Transactional
    public String chartDelete(String ACC_NO) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_CHART_COSTLIST   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        db.update(sql.toString(), parms);
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_CHART_COMPANY   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        db.update(sql.toString(), parms);
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_CHART_BALIST   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        db.update(sql.toString(), parms);
        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_COST_ALLOCATION_SETUP   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_CHART   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        db.update(sql.toString(), parms);

        return null;
        //return true;
    }

    @Override
    public ChartCostCenter saveChartCostlist(ChartCostCenter chartCostlist) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("LIST_NO", chartCostlist.LIST_NO);
        params.put("COST_NO", chartCostlist.COST_NO);
        params.put("ACC_NO", chartCostlist.ACC_NO);
        params.put("COST_NAME", chartCostlist.COST_NAME);
        params.put("PS_NODE_ID", chartCostlist.PS_NODE_ID);
        params.put("SS_CREATOR", chartCostlist.SS_CREATOR);
        params.put("SS_CREATED_ON", chartCostlist.SS_CREATED_ON);
        params.put("SS_MODIFIER", chartCostlist.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", chartCostlist.SS_MODIFIED_ON);
        params.put("COMPANY_NO", chartCostlist.COMPANY_NO);
        params.put("SS_UPLOADED_ONBYTE", chartCostlist.SS_UPLOADED_ON);
        params.put("SS_IS_DELETED", chartCostlist.SS_IS_DELETED);
        params.put("SS_IS_UPLOADED", chartCostlist.SS_IS_UPLOADED);
        params.put("SS_OG_NO", chartCostlist.SS_OG_NO);
        if (chartCostlist.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           Map<String, Object> params1 = new HashMap<>();
            chartCostlist.LIST_NO = db.queryForObject(" SELECT S_AC_CHART_COSTLIST.NEXTVAL  FROM DUAL ", params1, String.class);
           // chartCostlist.LIST_NO = String.valueOf(keyDao.getPk("AC_CHART_COSTLIST"));
          
            params.put("LIST_NO", chartCostlist.LIST_NO);
            sql.append("   INSERT INTO AC_CHART_COSTLIST (LIST_NO,");
            sql.append("   COST_NO,");
            sql.append("   ACC_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:LIST_NO,");
            sql.append("   :COST_NO,");
            sql.append("   :ACC_NO,");
            sql.append("   :SS_CREATOR,");
             sql.append("  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), params);
            chartCostlist.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chartCostlist.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_CHART_COSTLIST");
            sql.append("   SET COST_NO = :COST_NO,");
            sql.append("   ACC_NO = :ACC_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("   SS_OG_NO = :SS_OG_NO,");
           // sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE LIST_NO = :LIST_NO");

            db.update(sql.toString(), params);

        } else if (chartCostlist.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_CHART_COSTLIST WHERE LIST_NO = :LIST_NO");
            db.update(sql.toString(), params);
        }
        return chartCostlist;
    }

    @Override
    public ChartCompany saveChartCompany(ChartCompany chartCompany) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("ACC_CHART_NO", chartCompany.ACC_CHART_NO);
        params.put("ACC_CHART_ID", chartCompany.ACC_CHART_ID);
        params.put("ACC_NO", chartCompany.ACC_NO);

        params.put("COMPANY_NO", chartCompany.COMPANY_NO);
        //   params.put("COMPANY_ID", chartCompany.COMPANY_ID);
        params.put("ACTIVE_STAT", chartCompany.ACTIVE_STAT);
       // params.put("ALLOCATION_PER", chartCompany.ALLOCATION_PER);
         params.put("PS_NODE_ID", chartCompany.PS_NODE_ID);
        params.put("SS_CREATOR", chartCompany.SS_CREATOR);
        params.put("SS_CREATED_ON", chartCompany.SS_CREATED_ON);
        params.put("SS_MODIFIER", chartCompany.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", chartCompany.SS_MODIFIED_ON);
        params.put("COMPANY_NO", chartCompany.COMPANY_NO);
        params.put("SS_UPLOADED_ONBYTE", chartCompany.SS_UPLOADED_ON);
        params.put("SS_IS_DELETED", chartCompany.SS_IS_DELETED);
        params.put("SS_IS_UPLOADED", chartCompany.SS_IS_UPLOADED);
        params.put("SS_OG_NO", chartCompany.SS_OG_NO);
        if (chartCompany.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            chartCompany.ACC_CHART_NO = db.queryForObject(" SELECT S_AC_CHART_COMPANY.NEXTVAL  FROM DUAL ", params1, String.class);
          //  chartCompany.ACC_CHART_NO = String.valueOf(keyDao.getPk("AC_CHART_COMPANY"));
            params.put("ACC_CHART_NO", chartCompany.ACC_CHART_NO);
            params.put("ACC_CHART_ID", chartCompany.ACC_CHART_NO);
            sql.append("   INSERT INTO AC_CHART_COMPANY (ACC_CHART_NO,");
            sql.append("   ACC_CHART_ID,");
            sql.append("   ACC_NO,");
            sql.append("   COMPANY_NO,");
            //  sql.append("   COMPANY_ID,");
            //  sql.append("   ACTIVE_STAT,");
            // sql.append("   SS_CREATOR,");
            // sql.append("   SS_COMPANY_NO,");
            sql.append("   SS_OG_NO)");
            sql.append("   VALUES (:ACC_CHART_NO,");
            sql.append("   :ACC_CHART_ID,");
            sql.append("   :ACC_NO,");
            sql.append("   :COMPANY_NO,");
            //  sql.append("   :COMPANY_ID,");
            //  sql.append("   :ACTIVE_STAT,");
            //   sql.append("   :SS_CREATOR,");
            //  sql.append("   :SS_COMPANY_NO,");
            sql.append("   :SS_OG_NO)");

            db.update(sql.toString(), params);
            chartCompany.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chartCompany.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_CHART_COMPANY");
            sql.append("   SET ACC_CHART_ID = :ACC_CHART_ID,");
            sql.append("   ACC_NO = :ACC_NO,");
            sql.append("   COMPANY_NO = :COMPANY_NO,");
            // sql.append("   COMPANY_ID = :COMPANY_ID,");
            sql.append("   ACTIVE_STAT = :ACTIVE_STAT,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            // sql.append("   SS_COMPANY_NO = :SS_COMPANY_NO,");
           // sql.append("   SS_OG_NO = :SS_OG_NO");
            sql.append("   WHERE ACC_CHART_NO = :ACC_CHART_NO");

            db.update(sql.toString(), params);

        } else if (chartCompany.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_CHART_COMPANY WHERE ACC_CHART_NO = :ACC_CHART_NO");
            db.update(sql.toString(), params);
        }
        return chartCompany;
    }

   
    @Override
    public ChartBA saveChartBA(ChartBA chartBa) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("LIST_NO", chartBa.LIST_NO);
        params.put("ACC_NO", chartBa.ACC_NO);
        params.put("ACC_NO", chartBa.ACC_NO);
      params.put("PS_NODE_ID", chartBa.PS_NODE_ID);
        params.put("BA_NO", chartBa.BA_NO);
        params.put("BA_NAME", chartBa.BA_NAME);
        //   params.put("COMPANY_ID", chartCompany.COMPANY_ID);

        params.put("SS_CREATOR", chartBa.SS_CREATOR);
        params.put("SS_CREATED_ON", chartBa.SS_CREATED_ON);
        params.put("SS_MODIFIER", chartBa.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", chartBa.SS_MODIFIED_ON);
        params.put("COMPANY_NO", chartBa.COMPANY_NO);
        params.put("SS_UPLOADED_ONBYTE", chartBa.SS_UPLOADED_ON);
        params.put("SS_IS_DELETED", chartBa.SS_IS_DELETED);
        params.put("SS_IS_UPLOADED", chartBa.SS_IS_UPLOADED);
        params.put("SS_OG_NO", chartBa.SS_OG_NO);
        if (chartBa.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
              Map<String, Object> params1 = new HashMap<>();
             chartBa.LIST_NO = db.queryForObject(" SELECT S_AC_CHART_BALIST.NEXTVAL  FROM DUAL ", params1, String.class);
           // chartBa.LIST_NO = String.valueOf(keyDao.getPk("AC_CHART_BALIST"));
            params.put("LIST_NO", chartBa.LIST_NO);

            sql.append("   INSERT INTO AC_CHART_BALIST (LIST_NO,");
            sql.append("   ACC_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   BA_NO)");

            sql.append("   VALUES (:LIST_NO,");
            sql.append("   :ACC_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :BA_NO)");

            db.update(sql.toString(), params);
            chartBa.SQL_STATE = KEY.SQL_UPDATE;

        } else if (chartBa.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_CHART_BALIST");
            sql.append("   SET ACC_NO = :ACC_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   BA_NO = :BA_NO");
            sql.append("   WHERE LIST_NO = :LIST_NO");

            db.update(sql.toString(), params);

        } else if (chartBa.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_CHART_BALIST WHERE LIST_NO = :LIST_NO");
            db.update(sql.toString(), params);
        }
        return chartBa;
    }


    @Override
    public CostAllocationSetup saveCoaAllocationsSetup(CostAllocationSetup costAlloSetup) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("ALLOCATION_NO", costAlloSetup.ALLOCATION_NO);
        params.put("ALLOCATION_PER", costAlloSetup.ALLOCATION_PER);
        params.put("ACC_NO", costAlloSetup.ACC_NO);
        params.put("COST_NO", costAlloSetup.COST_NO);
        params.put("COST_NAME", costAlloSetup.COST_NAME);
        params.put("BA_NO", costAlloSetup.BA_NO);
        //   params.put("COMPANY_ID", chartCompany.COMPANY_ID);
           params.put("PS_NODE_ID", costAlloSetup.PS_NODE_ID);
        params.put("SS_CREATOR", costAlloSetup.SS_CREATOR);
        params.put("SS_CREATED_ON", costAlloSetup.SS_CREATED_ON);
        params.put("SS_MODIFIER", costAlloSetup.SS_MODIFIER);
        params.put("SS_MODIFIED_ON", costAlloSetup.SS_MODIFIED_ON);
        params.put("COMPANY_NO", costAlloSetup.COMPANY_NO);
        params.put("SS_UPLOADED_ONBYTE", costAlloSetup.SS_UPLOADED_ON);
        params.put("SS_IS_DELETED", costAlloSetup.SS_IS_DELETED);
        params.put("SS_IS_UPLOADED", costAlloSetup.SS_IS_UPLOADED);
        params.put("SS_OG_NO", costAlloSetup.SS_OG_NO);
        if (costAlloSetup.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
            Map<String, Object> params1 = new HashMap<>();
            costAlloSetup.ALLOCATION_NO = db.queryForObject(" SELECT S_AC_COST_ALLOCATION_SETUP.NEXTVAL  FROM DUAL ", params1, String.class);
          //  costAlloSetup.ALLOCATION_NO = String.valueOf(keyDao.getPk("AC_COST_ALLOCATION_SETUP"));
            params.put("ALLOCATION_NO", costAlloSetup.ALLOCATION_NO);
            sql.append("   INSERT INTO AC_COST_ALLOCATION_SETUP (ALLOCATION_NO,");
            sql.append("   ALLOCATION_PER,");
            sql.append("   ACC_NO,");
            sql.append("   COST_NO,");
            sql.append("   BA_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO)");
            sql.append("   VALUES (:ALLOCATION_NO,");
            sql.append("   :ALLOCATION_PER,");
            sql.append("   :ACC_NO,");
            sql.append("   :COST_NO,");
            sql.append("   :BA_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO)");

            db.update(sql.toString(), params);
            costAlloSetup.SQL_STATE = KEY.SQL_UPDATE;

        } else if (costAlloSetup.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("   UPDATE AC_COST_ALLOCATION_SETUP");
            sql.append("   SET ALLOCATION_PER = :ALLOCATION_PER,");
            sql.append("   ACC_NO = :ACC_NO,");
            sql.append("   COST_NO = :COST_NO,");
            sql.append("   BA_NO = :BA_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("   SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("   SS_OG_NO = :SS_OG_NO,");
           // sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE ALLOCATION_NO = :ALLOCATION_NO");

            db.update(sql.toString(), params);

        } else if (costAlloSetup.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_COST_ALLOCATION_SETUP WHERE ALLOCATION_NO = :ALLOCATION_NO");
            db.update(sql.toString(), params);
        }
        return costAlloSetup;
    }
    
    @Override
    public String chartCompanyDelete(String ACC_NO) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        sql = new StringBuilder();
        sql.append(" DELETE FROM AC_CHART_COMPANY   WHERE ACC_NO=:ACC_NO");
        parms.put("ACC_NO", ACC_NO);
        

        return null;
        //return true;
    }
    
    @Override
    public void processApplyAll(Long accNo,Long companyNo, Long userNo) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("PS_AC1001_APPLY_ALL");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ACC_NO", accNo, Types.BIGINT)
                .addValue("G_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("G_USER_NO", userNo, Types.BIGINT);

        call.execute(in);
        
    }

}
