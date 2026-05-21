package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.in.dao.IN1299Dao;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class IN1299DaoOrcl implements IN1299Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    public IN1299DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procMainSubmit(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_APRV_SUBMIT", Long.parseLong(data.get("APRV_SUBMIT").toString()));

        Map result = spRepo.callProcedure(null, "PS_IN1299_SUBMIT", param);
        return result;

    }

    @Override
    public void procPostInsert(Map<String, Object> data) {

        Map<String, Object> param = new HashMap();
        param.put("P_REQ_NO", Long.parseLong(data.get("REQ_NO").toString()));
        param.put("P_BU_NO", Long.parseLong(data.get("REQ_FROM").toString()));
        
        spRepo.callProcedure(null, "PS_IN1299_POST_INSERT", param);

//        Map result = Collections.emptyMap();
//        try {
//            result = spRepo.callProcedure(null, "PS_IN1299_POST_INSERT", param);;
//        } catch (Exception e) {
//            System.out.println(e);
//        }

    }

    @Override
    public boolean checkIfChildExist(Map<String, Object> data) {

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT APPROVAL_NO FROM IN_REQAPPROVAL WHERE REQ_NO = :REQ_NO");

        try {
            Map res = db.queryForMap(sql.toString(), data);

            if (!res.isEmpty()) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            return false;
        }

    }

}
