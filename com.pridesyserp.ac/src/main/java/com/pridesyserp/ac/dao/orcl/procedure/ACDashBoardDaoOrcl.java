/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.ACDashBoardDao;
import com.pridesyserp.ac.model.DashBoard;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import java.sql.Types;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class ACDashBoardDaoOrcl  implements ACDashBoardDao {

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
    public ACDashBoardDaoOrcl(NamedParameterJdbcTemplate _db) {
//        ((JdbcTemplate) _db.getJdbcOperations()).setMaxRows(200);
        this.db = _db;
    }

    @Override
    public Map getTotalDrCrVoucher(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S1_SS1_TOTAL_DR_CR_VOUCHER");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }

     @Override
    public Map procApprovalStatus(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S2_SS1_APPROVAL_STATUS");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
    
     @Override
    public Map procAccountsReceivable(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S3_SS1_ACC_RECEIVABLE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
    
      @Override
    public Map procAccountsPayable(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S4_SS1_ACC_PAYABLE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
    
      @Override
    public Map procCashReceived(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S5_SS1_CASH_RECEIVED");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
     @Override
    public Map procCashPayment(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S6_SS1_CASH_PAYMENT");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
    
      @Override
    public Map procEmpAttendenceHistory(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S7_SS1_ATTENDANCE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
    
      @Override
    public Map procEmpLEaveHistory(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S7_SS2_LEAVE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
   
    
     @Override
    public Map procEmpNoticeHistory(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S7_SS3_NOTICE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
     @Override
    public Map procTradePayblePaid(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S8_SS1_PAYABLE_PAID");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
      @Override
    public Map procTradeReceivablePayble(DashBoard data) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withCatalogName("K_AC_USER_DASHBOARD").withProcedureName("P_S9_SS1_RECEIVABLE_PAYABLE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_ST_DATE", data.ST_DATE, Types.DATE)
                .addValue("P_END_DATE", data.END_DATE, Types.DATE)
                .addValue("G_COMPANY_NO", auth.getCompanyNo(), Types.BIGINT)
                .addValue("G_USER_NO", auth.getUserNo(), Types.BIGINT)
                .addValue("P_POST", "P", Types.VARCHAR);

        Map<String, Object> map = call.execute(in);

        return map;
    }
    
      
    
     



}
