/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1029Dao;
import com.pridesyserp.sa.jpa.entity.SaWithHoldingTax;
import com.pridesyserp.sa.jpa.entity.SaWithHoldingTaxSlab;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1029DaoOrcl implements SA1029Dao{
    
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1029DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public boolean deleteByData(SaWithHoldingTax data){
        Map<String,Object> params = new HashMap<>();
        params.put("POL_NO", data.POL_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        String sqldtl = "DELETE FROM SA_WITHHOLDTAX WHERE POL_NO=:POL_NO and COMPANY_NO=:COMPANY_NO";
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };

    @Override
    public boolean deleteByDtlData(SaWithHoldingTaxSlab data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SLAB_NO",data.SLAB_NO);
        String sqldtl = " DELETE FROM SA_WITHHOLDTAXSLAB WHERE SLAB_NO = :SLAB_NO";
       
        db.update(sqldtl, params);
        return true;
    };

    
    @Override
    public boolean saveSaWithHoldingTaxSlab(SaWithHoldingTaxSlab data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SLAB_NO",data.SLAB_NO);
        params.put("POL_NO",data.POL_NO);
        params.put("LOW_R",data.LOW_R);
        params.put("HI_R",data.HI_R);
        params.put("PERS",data.PERS);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("COMPANY_NO",auth.getCompanyNo());

        String sqldtl = " INSERT INTO SA_WITHHOLDTAXSLAB (SLAB_NO, COMPANY_NO, POL_NO, SS_CREATOR,SS_CREATED_ON, LOW_R, HI_R, PERS )"
                + " VALUES (:SLAB_NO, :COMPANY_NO, :POL_NO, :SS_CREATOR,TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :LOW_R, :HI_R, :PERS ) ";
       
        db.update(sqldtl, params);
        return true;
    };
    
    @Override
    public boolean updateSaWithHoldingTaxSlab(SaWithHoldingTaxSlab data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("PERS",data.PERS);
        params.put("HI_R",data.HI_R);
        params.put("LOW_R",data.LOW_R);
        params.put("POL_NO",data.POL_NO);
        params.put("SS_MODIFIER",auth.getUserNo());
        params.put("SLAB_NO",data.SLAB_NO);
        String sqldtl = " UPDATE SA_WITHHOLDTAXSLAB SET  "
                + "         PERS=:PERS, "
                + "         HI_R=:HI_R, "
                + "         LOW_R=:LOW_R, "
                + "         POL_NO=:POL_NO, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') "
                + "       WHERE SLAB_NO=:SLAB_NO ";
            db.update(sqldtl, params);
        return true;
    };
    
}
