/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1336Dao;
import com.pridesyserp.gr.jpa.entity.GrOrderfab;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Repository
public class GR1336DaoOrcl implements GR1336Dao{
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
    @Autowired
    private KeyDao keyDao;

    @Autowired
    public GR1336DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    
    @Override
    public boolean updateGrOrderfab(GrOrderfab data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("ORDERFAB_NO",data.ORDERFAB_NO);
        params.put("COLOR_FACT_TYPE",data.COLOR_FACT_TYPE);
        params.put("DEFAULT_FAB_COLOR",data.DEFAULT_FAB_COLOR);
        params.put("SS_MODIFIER",auth.getUserNo());

        String sqldtl = " UPDATE GR_ORDERFAB SET  "
                + "         COLOR_FACT_TYPE=:COLOR_FACT_TYPE, "
                + "         DEFAULT_FAB_COLOR=:DEFAULT_FAB_COLOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') "
                + "       WHERE ORDERFAB_NO=:ORDERFAB_NO ";
            db.update(sqldtl, params);
        return true;
    };
    
    
}
