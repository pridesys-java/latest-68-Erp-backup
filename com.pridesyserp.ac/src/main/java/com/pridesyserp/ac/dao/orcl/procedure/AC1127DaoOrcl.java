/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1127Dao;
import com.pridesyserp.ac.model.NegoDtl;
import com.pridesyserp.ac.model.NegoFund;
import com.pridesyserp.ac.model.Negotiation;
import com.pridesyserp.ac.model.RealPiDist;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import java.sql.Types;
import java.util.Calendar;
import java.util.HashMap;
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
 * @author LENOVO SL_1013
 *
 */
@Repository
public class AC1127DaoOrcl implements AC1127Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private JdbcTemplate dbTemplate;
    
    @Autowired
    private KeyDao keyDao;
        @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public AC1127DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

    @Override
    public Negotiation saveNegotiation(Negotiation negotiation) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("NEGOTIATION_NO", negotiation.NEGOTIATION_NO);
        params.put("ACC_NO", negotiation.ACC_NO);
        params.put("ACC_NO", negotiation.VTYPE_NO);
        params.put("NEGOTIATION_DATE", negotiation.NEGOTIATION_DATE);
        params.put("NEGOTIATION_DESCR", negotiation.NEGOTIATION_DESCR);
        params.put("NEG_EXCHANGE_RATE", negotiation.NEG_EXCHANGE_RATE);
        params.put("NEG_AMT", negotiation.NEG_AMT);
        params.put("RISD_AMT", negotiation.RISD_AMT);
        params.put("REALIZATION_DATE", negotiation.REALIZATION_DATE);
        params.put("EXCHANGE_RATE", negotiation.EXCHANGE_RATE);
        params.put("GL_POST_REALDATE", negotiation.GL_POST_REALDATE);
        params.put("COST_NO", negotiation.COST_NO);
        params.put("NEG_CURRENCY_NO", negotiation.NEG_CURRENCY_NO);
        params.put("NEGO_VNO", negotiation.NEGO_VNO);
        // params.put("NEG_CURRENCY_NO", negotiation.NEG_CURRENCY_NO);
        params.put("SALESCONTRACT_NO", negotiation.SALESCONTRACT_NO);
        params.put("SS_CREATOR", negotiation.SS_CREATOR);
        params.put("SS_OG_NO", negotiation.SS_OG_NO);
        params.put("COMPANY_NO", negotiation.COMPANY_NO);
        params.put("SS_MODIFIER", negotiation.SS_MODIFIER);

        params.put("DOC_AMENDMENT", negotiation.DOC_AMENDMENT);
        params.put("CUSTOMER_NAME", negotiation.CUSTOMER_NAME);
        params.put("CUSTOMER_NO", negotiation.CUSTOMER_NO);
        params.put("COST_NAME", negotiation.COST_NAME);
        params.put("OWN_BANKDTL_NO", negotiation.OWN_BANKDTL_NO);
        params.put("CUR_NO", negotiation.CUR_NO);
        params.put("C_NAME", negotiation.C_NAME);
        params.put("CURRENCY", negotiation.CURRENCY);
        params.put("DISPLAY", negotiation.DISPLAY);
        params.put("CURRENCY_NO", negotiation.CURRENCY_NO);
        params.put("FILE_NAME", negotiation.FILE_NAME);
        params.put("LC_VALUE", negotiation.LC_VALUE);
        params.put("PO_VALUE", negotiation.PO_VALUE);
        params.put("REAL_CURRENCY", negotiation.REAL_CURRENCY);
        params.put("NEG_CURRENCY", negotiation.NEG_CURRENCY);       
        params.put("MODULE", negotiation.MODULE);
        params.put("NEG_RISD_AMT", negotiation.NEG_RISD_AMT);
        params.put("PO_VALUE", negotiation.PO_VALUE);
        params.put("VOUCHER_POST_FLAG", negotiation.VOUCHER_POST_FLAG);
         params.put("NEG_BASE_AMT", negotiation.NEG_BASE_AMT);

        if (negotiation.SQL_STATE == KEY.SQL_INSERT) {

            // sequence generate
           // Map<String, Object> params1 = new HashMap<>();
           // negotiation.NEGOTIATION_NO = db.queryForObject(" SELECT S_SL_NEGOTIATION.NEXTVAL FROM DUAL ", params1, Long.class);
            negotiation.NEGOTIATION_NO = keyDao.getPk("SL_NEGOTIATION");
            params.put("NEGOTIATION_NO", negotiation.NEGOTIATION_NO);

            sql.append("   INSERT INTO SL_NEGOTIATION (");
            sql.append("   NEGOTIATION_NO,");
            sql.append("   NEGOTIATION_DATE,");
            sql.append("   NEGOTIATION_DESCR,");
            sql.append("   NEG_EXCHANGE_RATE,");
            sql.append("   NEG_AMT,");
            sql.append("   RISD_AMT,");
            sql.append("   REALIZATION_DATE,");
            sql.append("   EXCHANGE_RATE,");
            sql.append("   GL_POST_REALDATE,");
            sql.append("   COST_NO,");
            sql.append("   NEG_CURRENCY_NO,");
            sql.append("   NEGO_VNO,");
            // sql.append("   NEG_CURRENCY_NO,");
            sql.append("   SALESCONTRACT_NO,");
            sql.append("   SS_CREATOR,");
             sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO )");
            sql.append("   VALUES ( :NEGOTIATION_NO,");
            sql.append("   :NEGOTIATION_DATE,");
            sql.append("   :NEGOTIATION_DESCR,");
            sql.append("   :NEG_EXCHANGE_RATE,");
            sql.append("   :NEG_AMT,");
            sql.append("   :RISD_AMT,");
            sql.append("   :REALIZATION_DATE,");
            sql.append("   :EXCHANGE_RATE,");
            sql.append("   :GL_POST_REALDATE,");
            sql.append("   :COST_NO,");
            sql.append("   :NEG_CURRENCY_NO,");
            sql.append("   :NEGO_VNO,");
            // sql.append("   :NEG_CURRENCY_NO,");
            sql.append("   :SALESCONTRACT_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO )");
            db.update(sql.toString(), params);
            negotiation.SQL_STATE = KEY.SQL_UPDATE;
            //negotiation.REALPIDIST="1";
        } else if (negotiation.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE SL_NEGOTIATION SET ");
            sql.append("   NEGOTIATION_DATE = :NEGOTIATION_DATE,");
            sql.append("   NEGOTIATION_DESCR = :NEGOTIATION_DESCR,");
            sql.append("   NEG_EXCHANGE_RATE = :NEG_EXCHANGE_RATE,");
            sql.append("   NEG_AMT = :NEG_AMT,");
            sql.append("   RISD_AMT = :RISD_AMT,");
            sql.append("   REALIZATION_DATE = :REALIZATION_DATE,");
            sql.append("   EXCHANGE_RATE = :EXCHANGE_RATE,");
            sql.append("   GL_POST_REALDATE = :GL_POST_REALDATE,");
            sql.append("   COST_NO = :COST_NO,");
            sql.append("   NEG_CURRENCY_NO = :NEG_CURRENCY_NO,");
            sql.append("   NEGO_VNO = :NEGO_VNO,");
            //  sql.append("   NEG_CURRENCY_NO = :NEG_CURRENCY_NO,");
            sql.append("   SALESCONTRACT_NO = :SALESCONTRACT_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
           // sql.append("   SS_OG_NO = :SS_OG_NO,");
           // sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE NEGOTIATION_NO = :NEGOTIATION_NO");

            db.update(sql.toString(), params);
        } else if (negotiation.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM SL_NEGOTIATION WHERE NEGOTIATION_NO = :NEGOTIATION_NO");
            db.update(sql.toString(), params);
        }

        Negotiation.NEGO_NO = negotiation.NEGOTIATION_NO;
        return negotiation;
    }

    @Override
    public NegoDtl saveNegoDtl(NegoDtl negoDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("NEGODOCDTL_NO", negoDtl.NEGODOCDTL_NO);
        params.put("NEGOTIATION_NO", negoDtl.NEGOTIATION_NO);
        params.put("DOC_NO", negoDtl.DOC_NO);
        params.put("SS_CREATOR", negoDtl.SS_CREATOR);
        params.put("SS_OG_NO", negoDtl.SS_OG_NO);
        params.put("COMPANY_NO", negoDtl.COMPANY_NO);
        params.put("SS_MODIFIER", negoDtl.SS_MODIFIER);
        params.put("DOC_ID", negoDtl.DOC_ID);
        params.put("DOC_REF_ID", negoDtl.DOC_REF_ID);
        params.put("TOTAL_BASE_VALUE", negoDtl.TOTAL_BASE_VALUE);
        params.put("TOTAL_VALUE", negoDtl.TOTAL_VALUE);
        params.put("MATURITY_DATE", negoDtl.MATURITY_DATE);
        params.put("DELAYED_DATE", negoDtl.DELAYED_DATE);

        if (negoDtl.SQL_STATE == KEY.SQL_INSERT) {
            //  Map<String, Object> params1 = new HashMap<>();
            //negoDtl.NEGODOCDTL_NO = db.queryForObject(" SELECT S_SL_NEGODOCDTL.NEXTVAL  FROM DUAL ", params1, String.class);
            negoDtl.NEGODOCDTL_NO = String.valueOf(keyDao.getPk("SL_NEGODOCDTL"));
            params.put("NEGODOCDTL_NO", negoDtl.NEGODOCDTL_NO);

            sql.append("   INSERT INTO SL_NEGODOCDTL (");
            sql.append("   NEGODOCDTL_NO,");
            sql.append("   NEGOTIATION_NO,");
            sql.append("   DOC_NO,");
            sql.append("   SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("   SS_OG_NO,");
            sql.append("   COMPANY_NO )");
            sql.append("   VALUES ( :NEGODOCDTL_NO,");
            sql.append("   :NEGOTIATION_NO,");
            sql.append("   :DOC_NO,");
            sql.append("   :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("   :SS_OG_NO,");
            sql.append("   :COMPANY_NO )");

            db.update(sql.toString(), params);
            negoDtl.SQL_STATE = KEY.SQL_UPDATE;

        } else if (negoDtl.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE SL_NEGODOCDTL SET ");
            sql.append("   NEGOTIATION_NO = :NEGOTIATION_NO,");
            sql.append("   DOC_NO = :DOC_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
          //  sql.append("   SS_OG_NO = :SS_OG_NO,");
          //  sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE NEGODOCDTL_NO = :NEGODOCDTL_NO");

            db.update(sql.toString(), params);

        } else if (negoDtl.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM SL_NEGODOCDTL WHERE NEGODOCDTL_NO = :NEGODOCDTL_NO");
            db.update(sql.toString(), params);
        }
        return negoDtl;
    }

    @Override
    public NegoFund saveNegoFund(NegoFund negoFund) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("FUND_DISTRIBUTION_NO", negoFund.FUND_DISTRIBUTION_NO);
        params.put("NEGOTIATION_NO", negoFund.NEGOTIATION_NO);
        params.put("ACC_NO", negoFund.ACC_NO);
        params.put("DR", negoFund.DR);
        params.put("CR", negoFund.CR);
        params.put("CURRENCY_NO", negoFund.CURRENCY_NO);
        params.put("EXCHANGE_RATE", negoFund.EXCHANGE_RATE);
        params.put("ACC_NAME", negoFund.ACC_NAME);
        params.put("C_NAME", negoFund.C_NAME);
        params.put("CR_E", negoFund.CR_E);
        params.put("DR_E", negoFund.DR_E);
        params.put("COST_NAME", negoFund.COST_NAME);
        params.put("BA_NAME", negoFund.BA_NAME);
        params.put("PROMPT", negoFund.PROMPT);
        params.put("COST_NO", negoFund.COST_NO);
        params.put("BA_NO", negoFund.BA_NO);
        params.put("SS_CREATOR", negoFund.SS_CREATOR);
        params.put("SS_OG_NO", negoFund.SS_OG_NO);
        params.put("COMPANY_NO", negoFund.COMPANY_NO);
        params.put("SS_MODIFIER", negoFund.SS_MODIFIER);

        if (negoFund.SQL_STATE == KEY.SQL_INSERT) {
           // Map<String, Object> params1 = new HashMap<>();
           // negoFund.FUND_DISTRIBUTION_NO = db.queryForObject(" SELECT S_SL_NEGOFUND.NEXTVAL  FROM DUAL ", params1, Long.class);
            negoFund.FUND_DISTRIBUTION_NO = keyDao.getPk("SL_NEGOFUND");
            params.put("FUND_DISTRIBUTION_NO", negoFund.FUND_DISTRIBUTION_NO);

            sql.append("     INSERT INTO SL_NEGOFUND (");
            sql.append("     FUND_DISTRIBUTION_NO,");
            sql.append("     NEGOTIATION_NO,");
            sql.append("     ACC_NO,");
            sql.append("     DR,");
            sql.append("     CR,");
            sql.append("     CURRENCY_NO,");
            sql.append("     EXCHANGE_RATE,");
            sql.append("     COST_NO,");
            sql.append("     BA_NO,");
            sql.append("     SS_CREATOR,");
              sql.append("   SS_CREATED_ON,");
            sql.append("     SS_OG_NO,");
            sql.append("     COMPANY_NO )");
            sql.append("     VALUES ( :FUND_DISTRIBUTION_NO,");
            sql.append("     :NEGOTIATION_NO,");
            sql.append("     :ACC_NO,");
            sql.append("     :DR,");
            sql.append("     :CR,");
            sql.append("     :CURRENCY_NO,");
            sql.append("     :EXCHANGE_RATE,");
            sql.append("     :COST_NO,");
            sql.append("     :BA_NO,");
            sql.append("     :SS_CREATOR,");
             sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("     :SS_OG_NO,");
            sql.append("     :COMPANY_NO )");

            db.update(sql.toString(), params);
            negoFund.SQL_STATE = KEY.SQL_UPDATE;

        } else if (negoFund.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE SL_NEGOFUND SET ");
            sql.append("   NEGOTIATION_NO = :NEGOTIATION_NO,");
            sql.append("   ACC_NO = :ACC_NO,");
            sql.append("   DR = :DR,");
            sql.append("   CR = :CR,");
            sql.append("   CURRENCY_NO = :CURRENCY_NO,");
            sql.append("   EXCHANGE_RATE = :EXCHANGE_RATE,");
            sql.append("   COST_NO = :COST_NO,");
            sql.append("   BA_NO = :BA_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            //sql.append("   SS_OG_NO = :SS_OG_NO,");
         //   sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE FUND_DISTRIBUTION_NO = :FUND_DISTRIBUTION_NO");
            db.update(sql.toString(), params);

        } else if (negoFund.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM SL_NEGOFUND WHERE FUND_DISTRIBUTION_NO = :FUND_DISTRIBUTION_NO");
            db.update(sql.toString(), params);
        }
        return negoFund;
    }

    @Override
    public RealPiDist saveRealPiDist(RealPiDist realPiDist) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        params.put("REALPIDIST_NO", realPiDist.REALPIDIST_NO);
        params.put("AMOUNT", realPiDist.AMOUNT);
        params.put("SI_NO", realPiDist.SI_NO);
        params.put("PI_NO", realPiDist.PI_NO);
        params.put("AMOUNT_BASE", realPiDist.AMOUNT_BASE);
        params.put("FUND_DISTRIBUTION_NO", realPiDist.FUND_DISTRIBUTION_NO);
        params.put("PI_ID", realPiDist.PI_ID);

        params.put("SS_CREATOR", realPiDist.SS_CREATOR);
        params.put("SS_OG_NO", realPiDist.SS_OG_NO);
        params.put("COMPANY_NO", realPiDist.COMPANY_NO);
        params.put("SS_MODIFIER", realPiDist.SS_MODIFIER);

        if (realPiDist.SQL_STATE == KEY.SQL_INSERT) {
           // Map<String, Object> params1 = new HashMap<>();
            //realPiDist.REALPIDIST_NO = db.queryForObject(" SELECT S_SL_REALPIDIST.NEXTVAL FROM DUAL ", params1, String.class);
            realPiDist.REALPIDIST_NO = String.valueOf(keyDao.getPk("SL_REALPIDIST"));            
            params.put("REALPIDIST_NO", realPiDist.REALPIDIST_NO);
            
            sql.append("    INSERT INTO SL_REALPIDIST (");
            sql.append("    REALPIDIST_NO,");
            sql.append("    AMOUNT,");
            sql.append("    SI_NO,");
            sql.append("    PI_NO,");
            sql.append("    SS_CREATOR,");
            sql.append("   SS_CREATED_ON,");
            sql.append("    SS_OG_NO,");
            sql.append("    COMPANY_NO )");
            sql.append("    VALUES ( :REALPIDIST_NO,");
            sql.append("    :AMOUNT,");
            sql.append("    :SI_NO,");
            sql.append("    :PI_NO,");
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO,");
            sql.append("    :COMPANY_NO )");
            db.update(sql.toString(), params);
            realPiDist.SQL_STATE = KEY.SQL_UPDATE;

        } else if (realPiDist.SQL_STATE == KEY.SQL_UPDATE) {
            sql = new StringBuilder();
            sql.append("   UPDATE SL_REALPIDIST SET ");
            sql.append("   AMOUNT = :AMOUNT,");
            sql.append("   SI_NO = :SI_NO,");
            sql.append("   PI_NO = :PI_NO,");
            sql.append("   SS_MODIFIER = :SS_MODIFIER,");
             sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
          // sql.append("   SS_OG_NO = :SS_OG_NO,");
          //  sql.append("   COMPANY_NO = :COMPANY_NO");
            sql.append("   WHERE REALPIDIST_NO = :REALPIDIST_NO");
            db.update(sql.toString(), params);

        } else if (realPiDist.SQL_STATE == KEY.SQL_DELETE) {
            sql = new StringBuilder();
            sql.append("    DELETE FROM SL_REALPIDIST WHERE REALPIDIST_NO = :REALPIDIST_NO");
            db.update(sql.toString(), params);
        }
        return realPiDist;
    }
//222222

    @Override
    @Transactional
    public void updateNegotiation(Date postDate, Long negoNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   UPDATE SL_NEGOTIATION");
        sql.append("   SET GL_POST_NEGODATE = :P_POST_DATE");
        sql.append("   WHERE NEGOTIATION_NO=:P_NEGOTIATION_NO");
        params.put("P_POST_DATE", postDate);
        params.put("P_NEGOTIATION_NO", negoNo);
        db.update(sql.toString(), params);
    }

    //1111111
    @Override
    @Transactional
    public void removeNegoFund(Long negoNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   delete from SL_NEGOFUND");
        sql.append("    where NEGOTIATION_NO=:P_NEGOTIATION_NO");
        params.put("P_NEGOTIATION_NO", negoNo);

        db.update(sql.toString(), params);
    }

    @Override
    @Transactional
    public void updateNegotiationByNegoNo(Long negoNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        sql.append("   UPDATE SL_NEGOTIATION");
        sql.append("   SET GL_POST_NEGODATE = NULL");
        sql.append("   WHERE NEGOTIATION_NO=:P_NEGOTIATION_NO");
        params.put("P_NEGOTIATION_NO", negoNo);
        db.update(sql.toString(), params);
    }

    @Override

    public Map saveRealPIDist(Long custAccNo, Long accNo, Date negoDate, Long negoNo, Long salesContracNo,
            Double dr, Double cr, Long fundDistributionNo, String bankRefNo, Long custNo, Long costNo, String negoDesc,
            Long currencNo, Double exchangeRate, Long companyNo, Long empNo) {
        //params.put("ST_DATE", ParserUtils.getDate(params, "ST_DATE"));
        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("P_SL_REALPIDIST");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_CUST_ACC_NO", custAccNo, Types.BIGINT)
                .addValue("P_ACC_NO", accNo, Types.BIGINT)
                .addValue("P_NEGOTIATION_DATE", new Date(Calendar.getInstance().getTimeInMillis()), Types.DATE)
                .addValue("P_NEGOTIATION_NO", negoNo, Types.BIGINT)
                .addValue("P_SALESCONTRACT_NO", salesContracNo, Types.BIGINT)
                .addValue("P_DR", 100, Types.BIGINT)
                .addValue("P_CR", cr, Types.BIGINT)
                .addValue("P_FUND_DISTRIBUTION_NO", fundDistributionNo, Types.BIGINT)
                .addValue("P_BANK_REF_NO", bankRefNo, Types.VARCHAR)
                .addValue("P_CUST_NO", custNo, Types.BIGINT)
                .addValue("P_COST_NO", costNo, Types.BIGINT)
                .addValue("P_NEGOTIATION_DESCR", negoDesc, Types.VARCHAR)
                .addValue("P_CURRENCY_NO", currencNo, Types.BIGINT)
                .addValue("P_EXCHANGE_RATE", exchangeRate, Types.BIGINT)
                .addValue("P_COMPANY_NO", companyNo, Types.BIGINT)
                .addValue("P_EMP_NO", empNo, Types.BIGINT)
                .addValue("P_MSG", null, Types.VARCHAR);

        try {
            Map<String, Object> result = call.execute(in);
            return result;
        } catch (Exception e) {
            return null;
        }
//        try {
//
//            call.execute(in);
//
//        } catch (Exception e) {
//            System.out.println("" + e.getMessage());
//        }

    }

    @Override
    @Transactional
    public String negoDelete(String negoNo) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        sql = new StringBuilder();
        sql.append(" DELETE FROM SL_NEGODOCDTL WHERE NEGOTIATION_NO = :NEGOTIATION_NO");
        parms.put("NEGOTIATION_NO", negoNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SL_NEGOFUND WHERE NEGOTIATION_NO = :NEGOTIATION_NO");
        parms.put("NEGOTIATION_NO", negoNo);
        db.update(sql.toString(), parms);

        sql = new StringBuilder();
        sql.append(" DELETE FROM SL_NEGOTIATION WHERE NEGOTIATION_NO = :NEGOTIATION_NO");
        parms.put("NEGOTIATION_NO", negoNo);
        db.update(sql.toString(), parms);
        return null;
        //return true;
    }
    
     @Override
    @Transactional
    public Map savePostVoucher(NegoFund master) {

        Map<String, Object> param = new HashMap();
        param.put("P_POST_DATE", master.POST_DATE);
        param.put("P_GL_CHECK", master.GL_CHECK);
        param.put("P_VOUCHER_OPTION", master.VOUCHER_OPTION );
        param.put("P_NEGOTIATION_NO", master.NEGOTIATION_NO );
        param.put("P_NEGO_VNO", master.NEGO_VNO);
        
        Map result = spRepo.callProcedure(null, "PS_AC1127_POST_VOUCHER", param);
        return result;

    }
    
      @Override
    @Transactional
    public Map procGetNegoDescr(NegoFund master) {

        Map<String, Object> param = new HashMap();
        param.put("P_CUST_NO", master.CUST_NO);
        param.put("P_BANK_NO", master.BANK_NO);   
        
        Map result = spRepo.callProcedure(null, "PG_AC1127_NEGOTIATION_DESCR", param);
        return result;

    }

}
