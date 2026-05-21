/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

//import com.pridesyserp.ac.dao.AC1004Dao;
import com.pridesyserp.ac.dao.ACCommonDao;
import com.pridesyserp.ac.model.SystemErr;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
//import com.pridesyserp.core.constant.FixedValues.VoucherTypes;
import com.pridesyserp.core.utils.ParserUtils;
import java.sql.Types;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author pridesys
 */
@Repository
public class ACCommonDaoOrcl implements ACCommonDao {

//    private NamedParameterJdbcTemplate db;
//    private DataSource dbTemplate;
    private NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;
      @Autowired
    AuthService auth;
         @Autowired
    SpRepo spRepo;

    @Autowired
    public ACCommonDaoOrcl(NamedParameterJdbcTemplate _db) {
//        ((JdbcTemplate) _db.getJdbcOperations()).setMaxRows(200);
        this.db = _db;
    }

    @Override
    public List getVouchers(Map<String, Object> params) {

        // return db.queryForList(sql.toString(), params);
        Long queryOption = ParserUtils.getLong(params, "QUERY_OPTION");

        Date fromDate = ParserUtils.getDate(params, "FROM_DATE");
        Date toDate = ParserUtils.getDate(params, "FROM_DATE");
        Long chkFlag = ParserUtils.getLong(params, "CTRL_CHK");
        Long postFlag = ParserUtils.getLong(params, "CTRL_POST");
        Long vTypeNo = ParserUtils.getLong(params, "VTYPE_NO");
        Long vNo = ParserUtils.getLong(params, "V_NO");

        Long buNo = ParserUtils.getLong(params, "BU_NO");
        String moduleNo = ParserUtils.getString(params, "MODULE_NO");

        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(dbTemplate).withProcedureName("PG_ACCOMMON_VOUCHERS");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_QUERYOPTIONS", queryOption, Types.BIGINT)
                .addValue("P_FROM_DATE", fromDate, Types.DATE)
                .addValue("P_TO_DATE", toDate, Types.DATE)
                .addValue("P_CHECK_FLAG", chkFlag, Types.BIGINT)
                .addValue("P_POST_FLAG", postFlag, Types.BIGINT)
                .addValue("P_VTYPE_NO", vTypeNo, Types.BIGINT)
                .addValue("P_V_NO", vNo, Types.BIGINT)
                .addValue("P_BU_NO", buNo, Types.BIGINT)
                .addValue("P_MODULE_NO", moduleNo, Types.VARCHAR);
        return ParserUtils.getFirstListFromMap(jdbcCall.execute(in));

// List result = null;
//        try {
//            result = db.queryForList(sql.toString(), params);
//        } catch (Exception e) {
//        }
//        return result;
//    FG_AC_COMM_VOUCHER_LIST (
//   P_QUERYOPTIONS    NUMBER,
//   P_FROM_DATE       DATE,
//   P_TO_DATE         DATE,
//   P_CHECK_FLAG      NUMBER,
//   P_POST_FLAG       NUMBER,
//   P_VTYPE_NO        NUMBER,
//   P_V_NO            NUMBER,
//   P_BU_NO           NUMBER,
//   P_MODULE_NO       VARCHAR2,
    }

    @Override
    public List getNatures1(Long sNo) {

        sNo = sNo + 10;
        Long endNo = sNo + 10;
        StringBuilder sql = new StringBuilder();
        sql.append("   SELECT ACC_NO, ACC_NAME, SL, TOTAL");
        sql.append("   FROM(");
        sql.append("   SELECT ACC_NO, ACC_NAME, RANK() OVER(ORDER BY ACC_NAME, ACC_NO) SL,");
        sql.append("   SUM(1) OVER() TOTAL");
        sql.append("   FROM AC_CHART");
        sql.append("   )");
        sql.append("   WHERE SL BETWEEN :P_START AND :P_END");
        Map<String, Object> params = new HashMap<>();
        params.put("P_START", sNo);
        params.put("P_END", endNo);
        return db.queryForList(sql.toString(), params);
    }

    @Override
    public List getCountPayToAccount(Long chkNo) {
        StringBuilder sql = new StringBuilder();
        sql.append("   SELECT COUNT (PAY_TO_ACC_NO)V_ACC_CNT");
        sql.append("   FROM AC_CHECK_REGISTER");
        sql.append("   WHERE CHECK_NO = :P_CHECK_NO ");
        sql.append("   AND PAY_TO_ACC_NO IS NOT NULL");
        Map<String, Object> params = new HashMap<>();
        params.put("P_CHECK_NO", chkNo);
        return db.queryForList(sql.toString(), params);

        //        
//        FG_AC_COMM_BANK_CHEQUE_INFO (
//   P_QUERYOPTIONS=10       NUMBER,
//   P_CHECKBOOK_ID       VARCHAR2,
//   P_CHECKID            VARCHAR2,
//   P_ACC_NO             VARCHAR2,
        //P_CHECK_NO            NUMBER,
//   P_CHEQUE_AUTHO_NO    NUMBER,
    }

    @Override
    public List getCosCenterForAll(Long stNo, Long limtNo) {

        stNo = 0 + stNo;
        limtNo = stNo + limtNo;
        StringBuilder sql = new StringBuilder();
        sql.append("   SELECT COST_NO, COST_NAME");
        sql.append("   FROM(");
        sql.append("   SELECT COST_NO, COST_NAME, RANK() OVER(ORDER BY COST_NO) SL");
        sql.append("   FROM AC_COSTCENTER");
        sql.append("   )");
        sql.append("   WHERE SL BETWEEN :P_START_NO AND :P_LIMIT_NO");
       // sql.append("   WHERE SL BETWEEN " + stNo + " AND " + limtNo + "");

        //+ stDate +
        Map<String, Object> params = new HashMap<>();
        params.put("P_START_NO", stNo);
        params.put("P_LIMIT_NO", limtNo);
        return db.queryForList(sql.toString(), params);

    }

    @Override
    public SystemErr saveErrorLog(SystemErr errorLog) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        parms.put("SYSTEMERR_NO", errorLog.SYSTEMERR_NO);
        parms.put("ERR_MSG", errorLog.ERR_MSG);
        parms.put("ERR_URL", errorLog.ERR_URL);
        parms.put("ERR_LINENO", errorLog.ERR_LINENO);
        parms.put("ERR_COLUMNNO", errorLog.ERR_COLUMNNO);
        parms.put("ERR_CODE", errorLog.ERR_CODE);
        parms.put("ERR_DETAILS", errorLog.ERR_DETAILS);

        parms.put("ERR_TIMESTAMP", errorLog.ERR_TIMESTAMP);
        parms.put("ERR_SOLVE_STATUS", errorLog.ERR_SOLVE_STATUS);
        parms.put("ERR_TIMESTAMP", errorLog.ERR_TIMESTAMP);
        parms.put("LOGIN_USER_NO", errorLog.LOGIN_USER_NO);
        parms.put("LOGIN_COMPANY_NO", errorLog.LOGIN_COMPANY_NO);
        parms.put("ERR_SOLVE_BY", errorLog.ERR_SOLVE_BY);
        parms.put("ERR_SOLN_TIME", errorLog.ERR_SOLN_TIME);
        parms.put("ERR_SOLN_TYPE", errorLog.ERR_SOLN_TYPE);

        parms.put("DEV_COMMENT", errorLog.DEV_COMMENT);
        parms.put("SS_CREATOR", errorLog.SS_CREATOR);
        parms.put("SS_CREATED_ON", errorLog.SS_CREATED_ON);

        parms.put("SS_MODIFIER", errorLog.SS_MODIFIER);
        parms.put("SS_MODIFIED_ON", errorLog.SS_MODIFIED_ON);

        parms.put("SS_OG_NO", errorLog.SS_OG_NO);
        parms.put("COMPANY_NO", errorLog.COMPANY_NO);
        parms.put("SS_MODIFIER", errorLog.SS_MODIFIER);

        if (errorLog.SQL_STATE == KEY.SQL_INSERT) {
            sql = new StringBuilder();
            Map<String, Object> params1 = new HashMap<>();
            errorLog.SYSTEMERR_NO = db.queryForObject(" SELECT S_SA_SYSTEMERR.NEXTVAL  FROM DUAL ", params1, String.class);
            parms.put("SYSTEMERR_NO", errorLog.SYSTEMERR_NO);
            sql.append("  INSERT INTO SA_SYSTEMERR (SYSTEMERR_NO,");
            sql.append("  ERR_MSG,");
            sql.append("  ERR_URL,");
            sql.append("  ERR_LINENO,");
            sql.append("  ERR_COLUMNNO,");
            sql.append("  ERR_CODE,");
            sql.append("  ERR_DETAILS,");
            sql.append("  ERR_SOLVE_STATUS,");
            sql.append("  ERR_TIMESTAMP,");
            sql.append("  LOGIN_USER_NO,");
            sql.append("  LOGIN_COMPANY_NO,");
            sql.append("  SS_CREATOR,");
            sql.append("  SS_CREATED_ON,");
            sql.append("  SS_OG_NO,");
            sql.append("  COMPANY_NO)");
            sql.append("  VALUES (:SYSTEMERR_NO,");
            sql.append("  :ERR_MSG,");
            sql.append("  :ERR_URL,");
            sql.append("  :ERR_LINENO,");
            sql.append("  :ERR_COLUMNNO,");
            sql.append("  :ERR_CODE,");
            sql.append("  :ERR_DETAILS,");
            sql.append("  :ERR_SOLVE_STATUS,");
            sql.append("  :ERR_TIMESTAMP,");
            sql.append("  :LOGIN_USER_NO,");
            sql.append("  :LOGIN_COMPANY_NO,");
            sql.append("  :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("  :SS_OG_NO,");
            sql.append("  :COMPANY_NO)");

            db.update(sql.toString(), parms);
            errorLog.SQL_STATE = KEY.SQL_UPDATE;
        } else if (errorLog.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE SA_SYSTEMERR");
            sql.append("   SET ERR_MSG = :ERR_MSG,");
            sql.append("   ERR_URL = :ERR_URL,");
            sql.append("   ERR_LINENO = :ERR_LINENO,");
            sql.append("   ERR_COLUMNNO = :ERR_COLUMNNO,");
            sql.append("   ERR_CODE = :ERR_CODE,");
            sql.append("   ERR_DETAILS = :ERR_DETAILS,");
            sql.append("   ERR_SOLVE_STATUS = :ERR_SOLVE_STATUS,");
            sql.append("   ERR_SOLVE_BY = :ERR_SOLVE_BY,");
            sql.append("   ERR_SOLN_TIME = :ERR_SOLN_TIME,");
            sql.append("   ERR_SOLN_TYPE = :ERR_SOLN_TYPE,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   SS_OG_NO = :SS_OG_NO,");
            sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE SYSTEMERR_NO = :SYSTEMERR_NO");

            db.update(sql.toString(), parms);
        } else if (errorLog.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append(" DELETE FROM  SA_SYSTEMERR  WHERE SYSTEMERR_NO=:SYSTEMERR_NO");
            db.update(sql.toString(), parms);
        }

        return errorLog;
    }

    @Override
    public Map getCountCca() {
        StringBuilder sql = new StringBuilder();
        sql.append("   SELECT COUNT(*)TOTAL  FROM AC_COSTCENTER");
        Map<String, Object> params = new HashMap<>();

        return db.queryForMap(sql.toString(), params);
    }
    
     @Transactional
    @Override
    public Map userPageSizeg(String pageSize) {
        Map<String, Object> param = new HashMap();
        param.put("P_PAGE_SIZE", pageSize);    
        param.put("G_USER_NO", auth.getUserNo());
        Map result = spRepo.callProcedure(null, "PS_SA_COMM_USER_PAGE_SIZE", param);
        result.put("PAGE_SIZE", pageSize);
     
        return result;
    }
    @Transactional
    @Override
    public Map userTheme(String theme) {
        Map<String, Object> param = new HashMap();
        param.put("P_THEME", theme);
        param.put("G_USER_NO", auth.getUserNo());
        Map result = spRepo.callProcedure(null, "PS_SA_COMM_USER_THEME", param);
        result.put("THEME", theme);
        return result;
    }
    
    @Transactional
    @Override
    public Map saveSession(String osUsername,String osName,String osTimeZone,String osRegion
    ,String ipAddrOwn,String ipAddrcurr,String logonPcName,String appOsName,Long deviceNo) {
        Map<String, Object> param = new HashMap();
        param.put("P_OS_USER_NAME", osUsername);
        param.put("P_OS_NAME", osName);
        param.put("P_OS_TIMEZONE", osTimeZone);
        param.put("P_OS_REGION", osRegion);
        param.put("P_IP_ADDR_OWN", ipAddrOwn);
        param.put("P_IP_ADDR_CURR", ipAddrcurr);
        param.put("P_LOGON_PC_NAME", logonPcName);
        param.put("P_APP_OS_NAME", appOsName);
        param.put("P_DEVICE_NO", deviceNo);
       
        Map result = spRepo.callProcedure(null, "PG_SA_SESSION_INSERT", param);
        result.put("OS_USER_NAME", osUsername);
        result.put("OS_NAME", osName);
        result.put("OS_TIMEZONE", osTimeZone);
        result.put("OS_REGION", osRegion);
        result.put("IP_ADDR_OWN", ipAddrOwn);
        result.put("IP_ADDR_CURR", ipAddrcurr);
        result.put("LOGON_PC_NAME", logonPcName);
        result.put("APP_OS_NAME", appOsName);
        result.put("P_DEVICE_NO", deviceNo);
        return result;
    }

}
