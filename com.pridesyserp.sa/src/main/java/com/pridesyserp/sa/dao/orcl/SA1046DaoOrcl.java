package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1046Dao;
import com.pridesyserp.sa.jpa.entity.SaAppset;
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
public class SA1046DaoOrcl implements SA1046Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public SA1046DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public Map procCreateBu(SaAppset master){
        
        Map<String, Object> param = new HashMap();
        
        param.put("P_APPSET_NO", master.APPSET_NO);
        param.put("P_BU_NO", master.BU_NO);
        
        Map result = spRepo.callProcedure("PS_SA1046_NEW_BU_CREATE", param);
        return result;
    }

}
