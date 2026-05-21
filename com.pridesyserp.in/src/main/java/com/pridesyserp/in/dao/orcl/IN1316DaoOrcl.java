package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1312Dao;
import com.pridesyserp.in.dao.IN1315Dao;
import com.pridesyserp.in.dao.IN1316Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class IN1316DaoOrcl implements IN1316Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public IN1316DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public void saveDtl(Map<String, Object> params) {
        params.put("P_PURGROUP_NO", params.get("PURGROUP_NO"));
        params.put("G_COMPANY_NO", auth.getCompanyNo());
        params.put("G_USER_NO", auth.getUser());
        params.put("P_PURGROUPDTL_NO", params.get("PURGROUPDTL_NO"));
        params.put("P_PREQDTL_NO", params.get("PREQDTL_NO"));
        params.put("P_PURGROUPDTL_QTY", params.get("PURGROUPDTL_QTY"));

        spRepo.callProcedure("PS_IN1316_PURGROUPDTL_INSUPD", params);
    }

}
