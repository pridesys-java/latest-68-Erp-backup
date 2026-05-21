/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1323Dao;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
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
public class GR1323DaoOrcl implements GR1323Dao{
    
    private final NamedParameterJdbcTemplate db;
    
    @Autowired
    AuthService auth;
    
    @Autowired
    public GR1323DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean updateGrOrderacc(GrOrderacc data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("ORDERACC_NO",data.ORDERACC_NO );
        params.put("COLOR_FACT_TYPE",data.COLOR_FACT_TYPE);
        params.put("DEFAULT_ACC_COLOR",data.DEFAULT_ACC_COLOR);
        params.put("SS_MODIFIER",auth.getUserNo());

        String sqldtl = " UPDATE GR_ORDERACC SET  "
                + "         COLOR_FACT_TYPE=:COLOR_FACT_TYPE, "
                + "         DEFAULT_ACC_COLOR=:DEFAULT_ACC_COLOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') "
                + "       WHERE ORDERACC_NO=:ORDERACC_NO ";
            db.update(sqldtl, params);
        return true;
    };
    
}
