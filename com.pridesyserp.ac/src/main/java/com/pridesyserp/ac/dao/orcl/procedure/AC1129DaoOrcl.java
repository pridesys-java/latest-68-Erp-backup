/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1129Dao;
import com.pridesyserp.core.constant.KEY;
import java.sql.Date;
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
import com.pridesyserp.ac.model.TrnDtl;
import com.pridesyserp.core.utils.ParserUtils;
import java.util.Calendar;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1129DaoOrcl implements AC1129Dao {

    private NamedParameterJdbcTemplate db;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    AC1129DaoOrcl(NamedParameterJdbcTemplate db) {
        this.db = db;
    }

    @Override
    @Transactional
    public Map postTransactionAll(Date StartDate, Date endDate, Long empNo, Long companyNo, Long postflag) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("P_POST_TRN_RANGE");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_TRN_DATE_FROM", StartDate, Types.DATE)
                .addValue("P_TRN_DATE_TO", endDate, Types.DATE)
                .addValue("P_POST_FLAG", postflag, Types.BIGINT)
                .addValue("P_EMP_NO", empNo, Types.BIGINT)
                .addValue("P_POST_DATE", new Date(Calendar.getInstance().getTimeInMillis()), Types.DATE)
                .addValue("P_MSG", null, Types.VARCHAR);

        // call.execute(in);
        try {
            Map<String, Object> result = call.execute(in);
            return result;
        } catch (Exception e) {
            return null;
        }

    }

    @Override
    @Transactional
    public Map postTransaction(Date trnDate, Long currBu, Long trnNo, Long empNo, Long companyNo, Long postflag, Date postDate, Long refFlag) {

        SimpleJdbcCall call = new SimpleJdbcCall(dbTemplate).withProcedureName("P_POST_TRN");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_TRN_DATE", trnDate, Types.DATE)
                .addValue("P_CURR_BU", currBu, Types.BIGINT)
                .addValue("P_TRN_NO", trnNo, Types.BIGINT)
                .addValue("P_POST_FLAG", postflag, Types.BIGINT)
                .addValue("P_EMP_NO", empNo, Types.BIGINT)
                .addValue("P_POST_DATE", postDate, Types.DATE)
                .addValue("P_REF_FLAG", refFlag, Types.BIGINT)
                .addValue("P_MSG", null, Types.VARCHAR);

        Map<String, Object> result = call.execute(in);
        return result;

    }

    @Override
    public TrnDtl saveTrnDtl(TrnDtl trnDtl) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("ASSET_ACC_NO", trnDtl.ASSET_ACC_NO);
        params.put("TRN_NO", trnDtl.TRN_NO);
        params.put("OFFSET_ACC_NO", trnDtl.OFFSET_ACC_NO);
        params.put("TRND_NO", trnDtl.TRND_NO);

        params.put("ASSET_ACC_NAME", trnDtl.ASSET_ACC_NAME);
        params.put("ACC_CODE", trnDtl.ACC_CODE);
        params.put("BRAND", trnDtl.BRAND);
        params.put("ITEM_DESC", trnDtl.ITEM_DESC);
        params.put("DESCR", trnDtl.DESCR);

        params.put("ISU_QTY", trnDtl.ISU_QTY);
        params.put("ITEM_ID", trnDtl.ITEM_ID);
        params.put("ITEM_NAME", trnDtl.ITEM_NAME);
        params.put("ITEM_PATH", trnDtl.ITEM_PATH);
        params.put("MANUFACTURER_NAME", trnDtl.MANUFACTURER_NAME);

        params.put("MODEL_INFO", trnDtl.MODEL_INFO);
        params.put("OFFSET_ACC_NAME", trnDtl.OFFSET_ACC_NAME);
        params.put("ORIGIN", trnDtl.ORIGIN);
        params.put("RCV_QTY", trnDtl.RCV_QTY);
        params.put("SOURCE_TYPE", trnDtl.SOURCE_TYPE);

        if (trnDtl.SQL_STATE == KEY.SQL_UPDATE) {
            //   sql = new StringBuilder();
            sql.append("   UPDATE IN_TRNDTL");
            sql.append("   SET ASSET_ACC_NO= :ASSET_ACC_NO,");
            sql.append("   OFFSET_ACC_NO =:OFFSET_ACC_NO");
            sql.append("   WHERE TRN_NO=:TRN_NO AND TRND_NO=:TRND_NO");
            try {

                db.update(sql.toString(), params);
            } catch (Exception e) {
            }
        }
        return trnDtl;
    }
}
