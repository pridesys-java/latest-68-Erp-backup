/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1806Dao;
import com.pridesyserp.gr.jpa.entity.GrImport;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class GR1806DaoOrcl implements GR1806Dao {

    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;
  

    @Autowired
    public GR1806DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public void procCurrentStatus(GrImport master) {

        Map<String, Object> param = new HashMap();

        param.put("P_IMPORT_NO", master.IMPORT_NO);
        param.put("P_CURRENT_STATUS", master.CURRENT_STATUS);

        spRepo.callProcedure(null, "PS_GR1806_CURRENT_STATUS", param);

    }
    
     @Override
    
    public Map savePostVoucher(GrImport master) {

        Map<String, Object> param = new HashMap();
         param.put("P_IMPORT_NO", master.IMPORT_NO);
         param.put("P_BBLC_NO", master.BBLC_NO);
         param.put("P_GL_POSTING", master.GL_POSTING);
         param.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
         param.put("P_ACC_NAME", master.ACC_NAME);
         param.put("P_POST_DATE", master.POST_DATE);
         param.put("P_ACCEPTANCE_VALUE", master.ACCEPTANCE_VALUE);
         param.put("P_V_NO", master.V_NO);
         
         param.put("G_COMPANY_NO", auth.getCompanyNo());
         param.put("G_USER_NO", auth.getUserNo());
      

        Map result = spRepo.callProcedure(null, "PS_GR1806_POST_VOUCHER", param);
        return result;

    }
}
