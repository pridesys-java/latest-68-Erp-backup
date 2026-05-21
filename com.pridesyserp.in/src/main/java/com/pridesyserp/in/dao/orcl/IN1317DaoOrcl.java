package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.AppResponse;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.in.dao.IN1316Dao;
import com.pridesyserp.in.dao.IN1317Dao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class IN1317DaoOrcl implements IN1317Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1317DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public AppResponse removeDtl(long TRNDTLADJ_NO) {
        Map<String, Object> params = new HashMap<>();
        params.put("TRNDTLADJ_NO", TRNDTLADJ_NO);

        try {
            String sql = "delete from IN_LOCATION l where l.trndtladj_no = :TRNDTLADJ_NO";
            String sql2 = "delete from IN_TRNDTL l where l.trndtladj_no = :TRNDTLADJ_NO";
            String sql3 = "delete from IN_TRNDTLADJ l where l.trndtladj_no = :TRNDTLADJ_NO";

            db.update(sql, params);
            db.update(sql2, params);
            db.update(sql3, params);
            return AppResponse.build(HttpStatus.OK).body("Delete Success");
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }

    }

    @Override
    public AppResponse removeMaster(long TRNADJ_NO) {
        Map<String, Object> params = new HashMap<>();
        params.put("TRNADJ_NO", TRNADJ_NO);

        try {
            String sql1 = "DELETE FROM IN_LOCATION L WHERE L.TRNADJ_NO = :TRNADJ_NO";
            String sql2 = "DELETE FROM IN_TRNDTL L WHERE L.TRNADJ_NO = :TRNADJ_NO AND NVL(L.ISU_QTY,0) = 0";
            String sql3 = "DELETE FROM IN_TRNDTL L WHERE L.TRNADJ_NO = :TRNADJ_NO AND NVL(L.ISU_QTY,0) > 0";
            String sql4 = "DELETE FROM IN_TRN L WHERE L.TRNADJ_NO = :TRNADJ_NO AND L.TRNTYPE_NO = 380";
            String sql5 = "DELETE FROM IN_TRN L WHERE L.TRNADJ_NO = :TRNADJ_NO AND L.TRNTYPE_NO = 379";
            String sql6 = "DELETE FROM IN_TRNDTLADJ L WHERE L.TRNADJ_NO = :TRNADJ_NO";
            String sql7 = "DELETE FROM IN_TRNADJ L WHERE L.TRNADJ_NO = :TRNADJ_NO ";

            db.update(sql1, params);
            db.update(sql2, params);
            db.update(sql3, params);
            db.update(sql4, params);
            db.update(sql5, params);
            db.update(sql6, params);
            db.update(sql7, params);
            return AppResponse.build(HttpStatus.OK).body("Delete Success");
        } catch (Exception e) {
            return AppResponse.build(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

}
